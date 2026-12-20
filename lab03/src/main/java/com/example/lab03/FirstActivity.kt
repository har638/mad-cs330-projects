package com.example.lab03

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FirstActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_first)

        val etName = findViewById<EditText>(R.id.etName)
        val etRegId = findViewById<EditText>(R.id.etRegId)

        findViewById<Button>(R.id.btnSend).setOnClickListener {
            val name = etName.text.toString().trim()
            val regId = etRegId.text.toString().trim()
            if (name.isEmpty() || regId.isEmpty()) {
                Toast.makeText(this, "Fill both fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ---- Explicit Intent with data payload ----
            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("student_name", name)
                putExtra("reg_id", regId)
            }
            startActivity(intent)
        }
    }
}
