package com.example.ekzamenator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ManageTopicsActivity : AppCompatActivity() {

    private val topics = mutableListOf("Тема 1", "Тема 2", "Тема 3")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_manage_topics)

        val listView = findViewById<ListView>(R.id.listViewTopics)
        updateListView(listView)

        listView.setOnItemClickListener { _, _, position, _ ->
            showTopicDialog(position)
        }

        val btnAddTopic = findViewById<Button>(R.id.btnAddTopic)
        btnAddTopic.setOnClickListener {
            showAddTopicDialog(listView)
        }

        val btnBack = findViewById<Button>(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun updateListView(listView: ListView) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, topics)
        listView.adapter = adapter
    }

    private fun showTopicDialog(position: Int) {
        val topic = topics[position]

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Управление темой")
            .setMessage("Тема: $topic\n\nВыберите действие:")
            .setPositiveButton("Редактировать") { _, _ ->
                editTopic(position)
            }
            .setNegativeButton("Удалить") { _, _ ->
                deleteTopic(position)
            }
            .setNeutralButton("Отмена", null)
            .show()
    }

    private fun showAddTopicDialog(listView: ListView) {
        val input = EditText(this)
        input.hint = "Название темы"

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Добавить тему")
            .setView(input)
            .setPositiveButton("Добавить") { _, _ ->
                val newTopic = input.text.toString()
                if (newTopic.isNotEmpty()) {
                    topics.add(newTopic)
                    updateListView(listView)
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun editTopic(position: Int) {
        val input = EditText(this)
        input.setText(topics[position])

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Редактировать тему")
            .setView(input)
            .setPositiveButton("Сохранить") { _, _ ->
                val newName = input.text.toString()
                if (newName.isNotEmpty()) {
                    topics[position] = newName
                    updateListView(findViewById(R.id.listViewTopics))
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun deleteTopic(position: Int) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Удаление темы")
            .setMessage("Удалить тему '${topics[position]}'?")
            .setPositiveButton("Удалить") { _, _ ->
                topics.removeAt(position)
                updateListView(findViewById(R.id.listViewTopics))
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}