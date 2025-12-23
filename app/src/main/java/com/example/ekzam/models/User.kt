package com.example.ekzamenator.models

data class User(
    val username: String,
    val password: String,
    val role: String // "student" или "teacher"
)