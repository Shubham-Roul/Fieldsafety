package com.example.fieldsafety

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class GuideAdapter(context: Context, private val guides: List<Guide>) : ArrayAdapter<Guide>(context, 0, guides) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var listItemView = convertView
        if (listItemView == null) {
            listItemView = LayoutInflater.from(context).inflate(R.layout.guide_list_item, parent, false)
        }

        val currentGuide = guides[position]

        val titleTextView = listItemView!!.findViewById<TextView>(R.id.guide_title)
        titleTextView.text = currentGuide.title

        val descriptionTextView = listItemView.findViewById<TextView>(R.id.guide_description)
        descriptionTextView.text = currentGuide.description

        return listItemView
    }
}