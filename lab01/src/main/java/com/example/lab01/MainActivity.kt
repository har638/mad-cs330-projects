package com.example.lab01

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        const val ADMIN_ITEM_ID = 999          // id of the dynamic menu item
    }

    private var isAdmin = false                // toggled by the button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // (4) Attach a floating context menu to the TextView
        val tvLongPress = findViewById<TextView>(R.id.tvLongPress)
        registerForContextMenu(tvLongPress)

        // (3) Dynamically add/remove the Admin Panel item at runtime
        findViewById<Button>(R.id.btnToggleAdmin).setOnClickListener {
            isAdmin = !isAdmin
            Toast.makeText(
                this,
                if (isAdmin) "Admin ON - Admin Panel added"
                else "Admin OFF - Admin Panel removed",
                Toast.LENGTH_SHORT
            ).show()
            invalidateOptionsMenu()            // forces onPrepareOptionsMenu() to run again
        }
    }

    // ---------- (1)+(2) Static XML options menu ----------
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    // Runs every time the menu is about to be shown
    override fun onPrepareOptionsMenu(menu: Menu): Boolean {
        val exists = menu.findItem(ADMIN_ITEM_ID) != null
        if (isAdmin && !exists) {
            menu.add(Menu.NONE, ADMIN_ITEM_ID, Menu.NONE, "Admin Panel")
        } else if (!isAdmin && exists) {
            menu.removeItem(ADMIN_ITEM_ID)
        }
        return super.onPrepareOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_profile ->
                Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
            R.id.menu_settings ->
                Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
            R.id.menu_logout ->
                Toast.makeText(this, "Log Out clicked", Toast.LENGTH_SHORT).show()
            ADMIN_ITEM_ID ->
                Toast.makeText(this, "Admin Panel opened", Toast.LENGTH_SHORT).show()
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    // ---------- (4) Floating context menu ----------
    override fun onCreateContextMenu(
        menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menu.setHeaderTitle("Text Options")
        menu.add(0, 1, 0, "Copy")
        menu.add(0, 2, 0, "Edit")
        menu.add(0, 3, 0, "Delete")
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            1 -> Toast.makeText(this, "Copied", Toast.LENGTH_SHORT).show()
            2 -> Toast.makeText(this, "Edit", Toast.LENGTH_SHORT).show()
            3 -> Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
            else -> return super.onContextItemSelected(item)
        }
        return true
    }
}
