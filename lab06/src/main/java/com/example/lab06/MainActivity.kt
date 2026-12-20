package com.example.lab06

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private lateinit var tvBody: TextView
    private lateinit var progress: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        tvBody = findViewById(R.id.tvBody)
        progress = findViewById(R.id.progress)

        findViewById<Button>(R.id.btnFetch).setOnClickListener { fetchPost() }
    }

    private fun fetchPost() {
        progress.visibility = View.VISIBLE          // show loading state
        tvStatus.text = "Loading..."
        tvBody.text = ""

        // Background thread: never blocks the UI thread
        lifecycleScope.launch(Dispatchers.IO) {
            var code = -1
            var payload = ""
            try {
                val url = URL("https://jsonplaceholder.typicode.com/posts/1")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                conn.connectTimeout = 10000
                conn.readTimeout = 10000

                code = conn.responseCode           // verify 200 OK
                payload = if (code == HttpURLConnection.HTTP_OK) {
                    conn.inputStream.bufferedReader().readText()
                } else {
                    conn.errorStream?.bufferedReader()?.readText() ?: ""
                }
                conn.disconnect()
            } catch (e: Exception) {
                payload = "Error: ${e.message}"
            }

            // Back to the main thread to update the UI
            withContext(Dispatchers.Main) {
                progress.visibility = View.GONE     // hide loading state
                tvStatus.text =
                    if (code == 200) "HTTP Status: 200 OK"
                    else "HTTP Status: $code"
                tvBody.text = payload
            }
        }
    }
}
