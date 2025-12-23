package com.example.ekzamenator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.ekzamenator.models.TestResult

class StatisticsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_statistics)

        val isTeacherMode = intent.getBooleanExtra("teacher_mode", false)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)

        if (isTeacherMode) {
            tvTitle.text = "Статистика студентов"
        } else {
            tvTitle.text = "Мои результаты"
        }

        // Демо-результаты
        val results = listOf(
            TestResult("student", "Тема 1", "8/10", "23.12.2025"),
            TestResult("student", "Тема 2", "7/10", "22.12.2025"),
            TestResult("student2", "Тема 1", "9/10", "23.12.2025")
        )

        val filteredResults = if (isTeacherMode) {
            results
        } else {
            results.filter { it.username == "student" }
        }

        val listView = findViewById<ListView>(R.id.listViewStats)
        val items = filteredResults.map {
            "${it.username}: ${it.topic} - ${it.score} (${it.date})"
        }

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
        listView.adapter = adapter

        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
}