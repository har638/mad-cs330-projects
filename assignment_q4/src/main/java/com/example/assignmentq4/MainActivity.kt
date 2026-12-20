package com.example.assignmentq4

import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvCity: TextView
    private lateinit var progress: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        tvCity = findViewById(R.id.tvCity)
        progress = findViewById(R.id.progress)

        findViewById<Button>(R.id.btnFetch).setOnClickListener { fetchUser() }
    }

    private fun fetchUser() {
        progress.visibility = ProgressBar.VISIBLE
        tvStatus.text = "Fetching..."

        // Retrofit's suspend function performs the HTTP call on a background
        // thread automatically, so no NetworkOnMainThreadException can occur.
        lifecycleScope.launch {
            try {
                val user = RetrofitClient.api.getUser()   // GET users/1 -> 200 OK
                progress.visibility = ProgressBar.GONE
                tvStatus.text = "HTTP Status: 200 OK"
                tvName.text = "Name: ${user.name}"
                tvEmail.text = "Email: ${user.email}"
                tvCity.text = "City: ${user.address.city}"   // nested JSONObject
            } catch (e: Exception) {
                progress.visibility = ProgressBar.GONE
                tvStatus.text = "Error: ${e.message}"
            }
        }
    }
}
