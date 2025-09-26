package com.example.recyclerviewapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AnimalAdapter(
    private val animals: List<Animal>,
    private val onItemClick: (Animal) -> Unit
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    // ViewHolder класс
    class AnimalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivAnimalIcon: ImageView = itemView.findViewById(R.id.ivAnimalIcon)
        val tvAnimalName: TextView = itemView.findViewById(R.id.tvAnimalName)
    }

    // Создание ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_animal, parent, false)
        return AnimalViewHolder(view)
    }

    // Привязка данных к ViewHolder
    override fun onBindViewHolder(holder: AnimalViewHolder, position: Int) {
        val animal = animals[position]

        holder.tvAnimalName.text = animal.name

        // Установка обработчика клика
        holder.itemView.setOnClickListener {
            onItemClick(animal)
        }
    }

    // Количество элементов
    override fun getItemCount(): Int = animals.size
}