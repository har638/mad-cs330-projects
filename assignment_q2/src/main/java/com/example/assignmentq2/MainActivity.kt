package com.example.assignmentq2

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.FileNotFoundException

class MainActivity : AppCompatActivity() {

    private lateinit var etNote: EditText
    private lateinit var tvFileContent: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNote = findViewById(R.id.etNote)
        tvFileContent = findViewById(R.id.tvFileContent)

        findViewById<Button>(R.id.btnSaveNote).setOnClickListener { saveNote() }
        findViewById<Button>(R.id.btnReadNote).setOnClickListener { readNote() }
    }

    // Write the entered text to a private file: /data/data/<package>/files/notes.txt
    private fun saveNote() {
        val note = etNote.text.toString()
        if (note.isEmpty()) {
            Toast.makeText(this, "Type a note first", Toast.LENGTH_SHORT).show()
            return
        }
        openFileOutput("notes.txt", Context.MODE_PRIVATE).use { out ->
            out.write(note.toByteArray())
        }
        Toast.makeText(this, "Note saved to notes.txt", Toast.LENGTH_SHORT).show()
    }

    // Read the file back and display it; handle a missing file gracefully
    private fun readNote() {
        try {
            val content = openFileInput("notes.txt").use { input ->
                input.readBytes().decodeToString()
            }
            tvFileContent.text = content
        } catch (e: FileNotFoundException) {
            Toast.makeText(
                this, "notes.txt not found - save a note first",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
