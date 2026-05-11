package com.example.quiz2_app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val title = findViewById<TextView>(R.id.detailTitle)
        val name = findViewById<TextView>(R.id.detailName)
        val roll = findViewById<TextView>(R.id.detailRoll)
        val category = findViewById<TextView>(R.id.detailCategory)
        val priority = findViewById<TextView>(R.id.detailPriority)
        val description = findViewById<TextView>(R.id.detailDescription)
        val date = findViewById<TextView>(R.id.detailDate)
        val btnBack = findViewById<Button>(R.id.btnBack)

        title.text = intent.getStringExtra("title")
        name.text = "Student: " + intent.getStringExtra("name")
        roll.text = "Roll No: " + intent.getStringExtra("roll")
        category.text = "Category: " + intent.getStringExtra("category")
        priority.text = "Priority: " + intent.getStringExtra("priority")
        description.text = "Description: " + intent.getStringExtra("description")
        date.text = "Date: " + intent.getStringExtra("date")

        btnBack.setOnClickListener {
            finish()
        }
    }
}