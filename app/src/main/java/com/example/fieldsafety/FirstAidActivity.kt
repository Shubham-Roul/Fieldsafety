package com.example.fieldsafety

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class FirstAidActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_first_aid)

        val heartRateEditText = findViewById<EditText>(R.id.heart_rate_edit_text)
        val respiratoryRateEditText = findViewById<EditText>(R.id.respiratory_rate_edit_text)
        val temperatureEditText = findViewById<EditText>(R.id.temperature_edit_text)
        val startTriageButton = findViewById<Button>(R.id.start_triage_button)
        val triageResultText = findViewById<TextView>(R.id.triage_result_text)

        startTriageButton.setOnClickListener {
            val heartRate = heartRateEditText.text.toString().toIntOrNull()
            val respiratoryRate = respiratoryRateEditText.text.toString().toIntOrNull()
            val temperature = temperatureEditText.text.toString().toFloatOrNull()

            if (heartRate == null || respiratoryRate == null || temperature == null) {
                Toast.makeText(this, "Please enter all vital signs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val riskLevel = calculateRiskLevel(heartRate, respiratoryRate, temperature)
            triageResultText.text = "Risk Level: $riskLevel"
        }
    }

    private fun calculateRiskLevel(heartRate: Int, respiratoryRate: Int, temperature: Float): String {
        // These are just example rules. In a real application, these would be based on medical guidelines.
        return when {
            heartRate > 100 || heartRate < 60 -> "High"
            respiratoryRate > 20 || respiratoryRate < 12 -> "High"
            temperature > 38.0 -> "High"
            else -> "Low"
        }
    }
}