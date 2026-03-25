package com.example.myapplication

import android.os.Bundle
import android.widget.GridView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var gridViewPizzas: GridView

    // Lista de nombres
    private val nombresPizzas = listOf(
        "Margherita",
        "Pepperoni",
        "Hawaiana",
        "Cuatro Quesos",
        "BBQ",
        "Vegetariana",
        "Napolitana",
        "Diavola",
        "Funghi"
    )

    // Lista de imágenes (deben existir en res/drawable)
    private val imagenesPizzas = listOf(
        R.drawable.pizza_margherita,
        R.drawable.pizza_pepperoni,
        R.drawable.pizza_hawaiana,
        R.drawable.pizza_cuatro_quesos,
        R.drawable.pizza_bbq,
        R.drawable.pizza_vegetariana,
        R.drawable.pizza_napolitana,
        R.drawable.pizza_diavola,
        R.drawable.pizza_funghi
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        gridViewPizzas = findViewById(R.id.gridViewPizzas)

        val adapter = PizzaAdapter(this, nombresPizzas, imagenesPizzas)
        gridViewPizzas.adapter = adapter

        gridViewPizzas.setOnItemClickListener { _, _, position, _ ->
            val nombre = nombresPizzas[position]
            Toast.makeText(this, "Pizza: $nombre", Toast.LENGTH_SHORT).show()
        }
    }
}