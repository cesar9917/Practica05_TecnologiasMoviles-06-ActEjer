package com.cesar.catalogo

import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var recyclerView: RecyclerView

    private val listaProductos = listOf(
        Producto("Calentadora", 1, 120.0, R.drawable.calentadora),
        Producto("Cocina", 1, 850.0, R.drawable.cocina),
        Producto("Escritorio", 1, 300.0, R.drawable.escritorio),
        Producto("Juego de mesa", 1, 150.0, R.drawable.juegomesa),
        Producto("Plancha", 1, 90.0, R.drawable.plancha),
        Producto("Refrigeradora", 1, 1800.0, R.drawable.refrigeradora)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView) // imagen grande
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val adapter = ProductoAdapter(listaProductos) { producto ->

            imageView.setImageResource(producto.imagen)

            Toast.makeText(
                this,
                "${producto.nombre}\nCantidad: ${producto.cantidad}\nPrecio: S/. ${producto.precio}",
                Toast.LENGTH_LONG
            ).show()
        }

        recyclerView.adapter = adapter
    }
}