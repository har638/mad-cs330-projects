package com.example.lab03

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private var studentName = ""
    private var regId = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Receive the extras sent by FirstActivity
        studentName = intent.getStringExtra("student_name") ?: "-"
        regId = intent.getStringExtra("reg_id") ?: "-"

        findViewById<TextView>(R.id.tvReceived).text =
            "Student Name: $studentName\nRegistration ID: $regId"

        // (a) Open a webpage - implicit intent
        findViewById<Button>(R.id.btnWeb).setOnClickListener {
            startActivity(
                Intent(Intent.ACTION_VIEW, Uri.parse("https://developer.android.com"))
            )
        }

        // (b) Open the phone dialer - implicit intent
        findViewById<Button>(R.id.btnDial).setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:03001234567")))
        }

        // (c) Share via the Android Share Sheet - implicit intent
        findViewById<Button>(R.id.btnShare).setOnClickListener {
            val share = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Student: $studentName ($regId)")
            }
            startActivity(Intent.createChooser(share, "Share student details"))
        }
    }
}
