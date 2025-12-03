package com.example.fieldsafety

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.fieldsafety.data.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TextIdentificationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_text_identification)

        val colorInput = findViewById<EditText>(R.id.color_input)
        val sizeInput = findViewById<EditText>(R.id.size_input)
        val featuresInput = findViewById<EditText>(R.id.features_input)
        val identifyButton = findViewById<Button>(R.id.identify_button)
        val resultText = findViewById<TextView>(R.id.result_text)

        val appDatabase = AppDatabase.getDatabase(applicationContext)
        val animalDao = appDatabase.animalDao()
        val plantDao = appDatabase.plantDao()

        identifyButton.setOnClickListener {
            val color = colorInput.text.toString().trim()
            val size = sizeInput.text.toString().trim()
            val features = featuresInput.text.toString().trim()

            val searchTerms = listOf(color, size, features).filter { it.isNotBlank() }

            if (searchTerms.isNotEmpty()) {
                lifecycleScope.launch(Dispatchers.IO) {
                    val animalResults = searchTerms
                        .flatMap { term -> animalDao.findAnimals("%${term}%") }
                        .distinct()
                        .map { it.name }

                    val plantResults = searchTerms
                        .flatMap { term -> plantDao.findPlants("%${term}%") }
                        .distinct()
                        .map { it.name }

                    val combinedResults = (animalResults + plantResults).distinct()

                    withContext(Dispatchers.Main) {
                        if (combinedResults.isNotEmpty()) {
                            val resultString = "Found: ${combinedResults.joinToString()}"
                            resultText.text = resultString
                        } else {
                            resultText.text = getString(R.string.animal_search_no_results)
                        }
                    }
                }
            } else {
                resultText.text = getString(R.string.animal_search_enter_description)
            }
        }
    }
}