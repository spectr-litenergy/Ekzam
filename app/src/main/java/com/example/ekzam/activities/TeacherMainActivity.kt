package com.example.ekzamenator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class TeacherMainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_teacher_main)

        val username = intent.getStringExtra("username") ?: "Преподаватель"
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        tvWelcome.text = "Добро пожаловать, $username!"

        val btnManageTopics = findViewById<Button>(R.id.btnManageTopics)
        btnManageTopics.setOnClickListener {
            startActivity(Intent(this, ManageTopicsActivity::class.java))
        }

        val btnViewStats = findViewById<Button>(R.id.btnViewStats)
        btnViewStats.setOnClickListener {
            startActivity(Intent(this, StatisticsActivity::class.java).apply {
                putExtra("teacher_mode", true)
            })
        }

        val btnAddQuestion = findViewById<Button>(R.id.btnAddQuestion)
        btnAddQuestion.setOnClickListener {
            startActivity(Intent(this, AddQuestionActivity::class.java))
        }

        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            finish()
        }
    }
}