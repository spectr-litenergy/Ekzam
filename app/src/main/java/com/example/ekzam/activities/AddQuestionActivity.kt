package com.example.ekzamenator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddQuestionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_question)

        val spinner = findViewById<Spinner>(R.id.spinnerTopic)
        val topics = arrayOf("Тема 1", "Тема 2", "Тема 3")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, topics)
        spinner.adapter = adapter

        val btnSave = findViewById<Button>(R.id.btnSave)
        btnSave.setOnClickListener {
            val question = findViewById<EditText>(R.id.etQuestion).text.toString()
            val option1 = findViewById<EditText>(R.id.etOption1).text.toString()
            val option2 = findViewById<EditText>(R.id.etOption2).text.toString()
            val option3 = findViewById<EditText>(R.id.etOption3).text.toString()
            val option4 = findViewById<EditText>(R.id.etOption4).text.toString()

            if (question.isNotEmpty() && option1.isNotEmpty() && option2.isNotEmpty()) {
                Toast.makeText(this, "Вопрос сохранен", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Заполните обязательные поля", Toast.LENGTH_SHORT).show()
            }
        }

        val btnCancel = findViewById<Button>(R.id.btnCancel)
        btnCancel.setOnClickListener {
            finish()
        }
    }
}