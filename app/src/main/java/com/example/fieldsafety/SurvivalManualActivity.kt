package com.example.fieldsafety

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SurvivalManualActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_survival_manual)

        val identifyFloraFaunaButton = findViewById<Button>(R.id.identify_flora_fauna_button)
        identifyFloraFaunaButton.setOnClickListener {
            val intent = Intent(this, TextIdentificationActivity::class.java)
            startActivity(intent)
        }

        val howToGuidesButton = findViewById<Button>(R.id.how_to_guides_button)
        howToGuidesButton.setOnClickListener {
            val intent = Intent(this, HowToGuidesActivity::class.java)
            startActivity(intent)
        }
    }
}