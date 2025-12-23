package com.example.ekzamenator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class StudentMainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_main)

        val username = intent.getStringExtra("username") ?: "Студент"
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        tvWelcome.text = "Добро пожаловать, $username!"

        // Темы для тестирования
        val topics = listOf("Тема 1", "Тема 2", "Тема 3")

        val listView = findViewById<ListView>(R.id.listViewTopics)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, topics)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, TestActivity::class.java)
            intent.putExtra("topic", topics[position])
            startActivity(intent)
        }

        val btnStats = findViewById<Button>(R.id.btnStats)
        btnStats.setOnClickListener {
            startActivity(Intent(this, StatisticsActivity::class.java))
        }

        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            finish()
        }
    }
}