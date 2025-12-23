package com.example.ekzamenator.models

data class Question(
    val id: Int,
    val topic: String,
    val text: String,
    val options: List<String>,
    val correctAnswer: Int
)