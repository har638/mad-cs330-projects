package com.example.lab04

import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etDisplayName: EditText
    private lateinit var swNotifications: Switch
    private lateinit var spinnerLanguage: Spinner

    // One XML file AppSettings.xml under /data/data/<package>/shared_prefs/
    private val prefs by lazy {
        getSharedPreferences("AppSettings", Context.MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etDisplayName = findViewById(R.id.etDisplayName)
        swNotifications = findViewById(R.id.swNotifications)
        spinnerLanguage = findViewById(R.id.spinnerLanguage)

        // Automatically populate saved UI states on every app launch
        restoreSettings()

        findViewById<Button>(R.id.btnSave).setOnClickListener { saveSettings() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearSettings() }
    }

    private fun saveSettings() {
        prefs.edit()
            .putString("display_name", etDisplayName.text.toString())
            .putBoolean("notifications_enabled", swNotifications.isChecked)
            .putString("language", spinnerLanguage.selectedItem.toString())
            .apply()                       // asynchronous, non-blocking write
        Toast.makeText(this, "Settings saved!", Toast.LENGTH_SHORT).show()
    }

    private fun restoreSettings() {
        etDisplayName.setText(prefs.getString("display_name", ""))
        swNotifications.isChecked = prefs.getBoolean("notifications_enabled", false)
        val language = prefs.getString("language", "English") ?: "English"
        val adapter = spinnerLanguage.adapter as ArrayAdapter<CharSequence>
        spinnerLanguage.setSelection(adapter.getPosition(language))
    }

    private fun clearSettings() {
        prefs.edit().clear().apply()       // removes every key from AppSettings.xml
        etDisplayName.setText("")
        swNotifications.isChecked = false
        spinnerLanguage.setSelection(0)
        Toast.makeText(this, "All settings cleared", Toast.LENGTH_SHORT).show()
    }
}
