package com.example.assignmentq1

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var swDarkMode: Switch

    // One XML file named UserPrefs is created under /data/data/<package>/shared_prefs/
    private val prefs by lazy {
        getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Apply the saved Dark Mode theme BEFORE inflating the UI so the screen
        // never flashes the wrong theme (no-op when the mode is already active)
        applyTheme(prefs.getBoolean("dark_mode", false))

        setContentView(R.layout.activity_main)

        etUsername = findViewById(R.id.etUsername)
        swDarkMode = findViewById(R.id.swDarkMode)

        // Automatically restore the saved username and switch state on every app start
        restorePreferences()

        findViewById<Button>(R.id.btnSave).setOnClickListener { savePreferences() }
        findViewById<Button>(R.id.btnLoad).setOnClickListener {
            restorePreferences()
            Toast.makeText(this, "Preferences loaded!", Toast.LENGTH_SHORT).show()
        }
    }

    // Store both values with the SharedPreferences editor (apply = async, non-blocking)
    private fun savePreferences() {
        prefs.edit()
            .putString("username", etUsername.text.toString())
            .putBoolean("dark_mode", swDarkMode.isChecked)
            .apply()
        applyTheme(swDarkMode.isChecked)   // the switch now really changes the theme
        Toast.makeText(this, "Preferences saved!", Toast.LENGTH_SHORT).show()
    }

    // Read the values back with safe defaults ("" and false)
    private fun restorePreferences() {
        etUsername.setText(prefs.getString("username", ""))
        swDarkMode.isChecked = prefs.getBoolean("dark_mode", false)
        applyTheme(swDarkMode.isChecked)
    }

    // Actually apply the Dark Mode switch: Theme.Material3.DayNight follows this mode
    private fun applyTheme(darkMode: Boolean) {
        AppCompatDelegate.setDefaultNightMode(
            if (darkMode) AppCompatDelegate.MODE_NIGHT_YES else AppCompatDelegate.MODE_NIGHT_NO
        )
    }
}
