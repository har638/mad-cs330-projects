package com.example.assignmentq3

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "CollegeDB"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "Students"
    }

    // Triggered ONCE, the first time the database file is created
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE $TABLE_NAME (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, " +
                    "rollNo TEXT)"
        )
    }

    // Triggered automatically when DATABASE_VERSION is increased (schema migration)
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // Insert one student using ContentValues
    fun insertStudent(name: String, rollNo: String): Boolean {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("name", name)
            put("rollNo", rollNo)
        }
        val rowId = db.insert(TABLE_NAME, null, values)
        db.close()
        return rowId != -1L
    }

    // Read every row with a Cursor and return it as a list of display strings
    fun getAllStudents(): List<String> {
        val students = mutableListOf<String>()
        val db = readableDatabase
        val cursor: Cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id"))
                val name = cursor.getString(cursor.getColumnIndexOrThrow("name"))
                val rollNo = cursor.getString(cursor.getColumnIndexOrThrow("rollNo"))
                students.add("$id. $name - $rollNo")
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return students
    }
}
