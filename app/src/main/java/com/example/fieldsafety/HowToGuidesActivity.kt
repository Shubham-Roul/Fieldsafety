package com.example.fieldsafety

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HowToGuidesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_how_to_guides)

        val guidesListView = findViewById<ListView>(R.id.guides_list_view)

        val guides = listOf(
            Guide("Building a Shelter", "Learn how to construct a basic shelter from natural materials to protect yourself from the elements."),
            Guide("Finding Water", "Discover safe methods for locating and purifying water sources in the wild."),
            Guide("Signaling for Help", "Master various techniques to signal for rescue, including mirrors, smoke, and ground signals.")
        )

        val adapter = GuideAdapter(this, guides)
        guidesListView.adapter = adapter
    }
}