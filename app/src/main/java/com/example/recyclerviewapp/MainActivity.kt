package com.example.recyclerviewapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var animalAdapter: AnimalAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация RecyclerView
        recyclerView = findViewById(R.id.recyclerView)

        // Создание списка животных
        val animals = listOf(
            Animal("Кот"),
            Animal("Собака"),
            Animal("Лев"),
            Animal("Тигр"),
            Animal("Слон"),
            Animal("Медведь"),
            Animal("Волк"),
            Animal("Лиса"),
            Animal("Заяц"),
            Animal("Олень")
        )

        // Настройка адаптера
        animalAdapter = AnimalAdapter(animals) { animal ->
            Toast.makeText(
                this,
                "Выбрано: ${animal.name}",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Настройка RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = animalAdapter
    }
}