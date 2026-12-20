package com.example.assignmentq3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etRollNo: EditText
    private lateinit var tvStudents: TextView
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etName = findViewById(R.id.etName)
        etRollNo = findViewById(R.id.etRollNo)
        tvStudents = findViewById(R.id.tvStudents)
        db = DatabaseHelper(this)

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            val name = etName.text.toString().trim()
            val rollNo = etRollNo.text.toString().trim()
            if (name.isEmpty() || rollNo.isEmpty()) {
                Toast.makeText(this, "Enter both name and roll no", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (db.insertStudent(name, rollNo)) {
                Toast.makeText(this, "Student added", Toast.LENGTH_SHORT).show()
                etName.text.clear()
                etRollNo.text.clear()
            }
        }

        findViewById<Button>(R.id.btnViewAll).setOnClickListener {
            val list = db.getAllStudents()
            tvStudents.text =
                if (list.isEmpty()) "No records yet"
                else list.joinToString("\n")
        }
    }
}
