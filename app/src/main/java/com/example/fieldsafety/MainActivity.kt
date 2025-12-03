package com.example.fieldsafety

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val firstAidButton = findViewById<Button>(R.id.first_aid_button)
        firstAidButton.setOnClickListener {
            val intent = Intent(this, FirstAidActivity::class.java)
            startActivity(intent)
        }

        val survivalManualButton = findViewById<Button>(R.id.survival_manual_button)
        survivalManualButton.setOnClickListener {
            val intent = Intent(this, SurvivalManualActivity::class.java)
            startActivity(intent)
        }

        val floraFaunaButton = findViewById<Button>(R.id.flora_fauna_button)
        floraFaunaButton.setOnClickListener {
            val intent = Intent(this, FloraFaunaActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}