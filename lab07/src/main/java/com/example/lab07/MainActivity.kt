package com.example.lab07

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    private lateinit var listUsers: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listUsers = findViewById(R.id.listUsers)
        findViewById<Button>(R.id.btnLoadUsers).setOnClickListener { loadUsers() }
    }

    private fun loadUsers() {
        lifecycleScope.launch(Dispatchers.IO) {
            var items: List<String> = emptyList()
            try {
                val url = URL("https://jsonplaceholder.typicode.com/users")
                val conn = url.openConnection() as HttpURLConnection
                conn.requestMethod = "GET"
                val raw = conn.inputStream.bufferedReader().readText()
                conn.disconnect()

                // ---- Parse the root JSONArray ----
                val rootArray = JSONArray(raw)
                val users = mutableListOf<User>()
                for (i in 0 until rootArray.length()) {
                    val obj = rootArray.getJSONObject(i)             // one user object
                    val address = obj.getJSONObject("address")       // nested object
                    val company = obj.getJSONObject("company")       // nested object

                    users.add(
                        User(
                            id = obj.getInt("id"),
                            name = obj.getString("name"),
                            email = obj.getString("email"),
                            city = address.getString("city"),
                            companyName = company.getString("name")
                        )
                    )
                }

                items = users.map {
                    "${it.name}\n${it.email}\nCity: ${it.city} - ${it.companyName}"
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG
                    ).show()
                }
            }

            // Populate the ListView on the UI thread
            withContext(Dispatchers.Main) {
                listUsers.adapter = ArrayAdapter(
                    this@MainActivity,
                    android.R.layout.simple_list_item_1,
                    items
                )
            }
        }
    }
}
