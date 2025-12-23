package com.example.ekzamenator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.ekzamenator.models.Question

class TestActivity : AppCompatActivity() {

    private lateinit var currentQuestions: List<Question>
    private var currentQuestionIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test)

        val topic = intent.getStringExtra("topic") ?: "Тема 1"
        val tvTopic = findViewById<TextView>(R.id.tvTopic)
        tvTopic.text = "Тестирование: $topic"

        // Загрузка вопросов по теме
        currentQuestions = loadQuestions(topic)

        showQuestion()

        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.setOnClickListener {
            checkAnswer()
            currentQuestionIndex++

            if (currentQuestionIndex < currentQuestions.size) {
                showQuestion()
            } else {
                finishTest()
            }
        }
    }

    private fun showQuestion() {
        val question = currentQuestions[currentQuestionIndex]
        val tvQuestion = findViewById<TextView>(R.id.tvQuestion)
        tvQuestion.text = "Вопрос ${currentQuestionIndex + 1}: ${question.text}"

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        radioGroup.removeAllViews()

        question.options.forEachIndexed { index, option ->
            val radioButton = RadioButton(this)
            radioButton.text = option
            radioButton.id = index
            radioGroup.addView(radioButton)
        }
    }

    private fun checkAnswer() {
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val selectedId = radioGroup.checkedRadioButtonId

        if (selectedId == currentQuestions[currentQuestionIndex].correctAnswer) {
            score++
        }
    }

    private fun finishTest() {
        val percentage = (score * 100) / currentQuestions.size

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Результат теста")
            .setMessage("Правильных ответов: $score из ${currentQuestions.size}\nРезультат: $percentage%")
            .setPositiveButton("OK") { _, _ ->
                finish()
            }
            .show()
    }

    private fun loadQuestions(topic: String): List<Question> {
        // Простые демо-вопросы
        return when (topic) {
            "Тема 1" -> listOf(
                Question(1, "Тема 1", "Что такое переменная?",
                    listOf("Место в памяти", "Тип данных", "Функция"), 0),
                Question(2, "Тема 1", "Какой тип для целых чисел?",
                    listOf("Int", "String", "Boolean"), 0)
            )
            "Тема 2" -> listOf(
                Question(3, "Тема 2", "Что такое массив?",
                    listOf("Структура данных", "Алгоритм", "Функция"), 0)
            )
            else -> listOf(
                Question(4, "Тема 3", "Что такое SQL?",
                    listOf("Язык запросов", "База данных", "Протокол"), 0)
            )
        }
    }
}