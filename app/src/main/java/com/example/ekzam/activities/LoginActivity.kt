package com.example.ekzamenator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        // Тестовые пользователи
        val users = listOf(
            mapOf("username" to "student", "password" to "123", "role" to "student"),
            mapOf("username" to "teacher", "password" to "123", "role" to "teacher")
        )

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString()
            val password = etPassword.text.toString()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = users.find { it["username"] == username && it["password"] == password }

            if (user != null) {
                val role = user["role"]!!
                val intent = if (role == "student") {
                    Intent(this, StudentMainActivity::class.java)
                } else {
                    Intent(this, TeacherMainActivity::class.java)
                }
                intent.putExtra("username", username)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
            }
        }
    }
}