package com.example.lab05

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.FileNotFoundException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etLogText: EditText
    private lateinit var tvLogContent: TextView
    private lateinit var etTitle: EditText
    private lateinit var etAuthor: EditText
    private lateinit var tvBooks: TextView
    private lateinit var db: BookDbHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etLogText = findViewById(R.id.etLogText)
        tvLogContent = findViewById(R.id.tvLogContent)
        etTitle = findViewById(R.id.etTitle)
        etAuthor = findViewById(R.id.etAuthor)
        tvBooks = findViewById(R.id.tvBooks)
        db = BookDbHelper(this)

        // ---- (1) Internal file storage ----
        findViewById<Button>(R.id.btnExportLog).setOnClickListener {
            val stamp = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date())
            val line = "$stamp - ${etLogText.text}\n"

            // MODE_APPEND keeps old lines and adds the new one at the end
            openFileOutput("activity_log.txt", Context.MODE_APPEND).use { out ->
                out.write(line.toByteArray())
            }
            Toast.makeText(this, "Log exported", Toast.LENGTH_SHORT).show()
            etLogText.text.clear()
        }

        findViewById<Button>(R.id.btnReadLog).setOnClickListener {
            try {
                val content = openFileInput("activity_log.txt").use { input ->
                    input.readBytes().decodeToString()
                }
                tvLogContent.text = content
            } catch (e: FileNotFoundException) {
                Toast.makeText(
                    this, "activity_log.txt not found yet", Toast.LENGTH_SHORT
                ).show()
            }
        }

        // ---- (2) SQLite database ----
        findViewById<Button>(R.id.btnAddBook).setOnClickListener {
            val title = etTitle.text.toString().trim()
            val author = etAuthor.text.toString().trim()
            if (title.isEmpty() || author.isEmpty()) {
                Toast.makeText(this, "Enter title and author", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (db.addBook(title, author)) {
                Toast.makeText(this, "Book added", Toast.LENGTH_SHORT).show()
                etTitle.text.clear()
                etAuthor.text.clear()
            }
        }

        findViewById<Button>(R.id.btnViewBooks).setOnClickListener {
            val books = db.getAllBooks()
            tvBooks.text =
                if (books.isEmpty()) "No books yet"
                else books.joinToString("\n")
        }
    }
}
