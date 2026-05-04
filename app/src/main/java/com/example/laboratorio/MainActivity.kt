package com.example.laboratorio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val piedra = findViewById<Button>(R.id.buttonPiedra)
        val papel = findViewById<Button>(R.id.buttonPapel)
        val tijera = findViewById<Button>(R.id.buttonTijera)

        piedra.setOnClickListener {sendEleccion("Piedra")}
        papel.setOnClickListener {sendEleccion("Papel")}
        tijera.setOnClickListener {sendEleccion("Tijera")}

    }

    private fun sendEleccion(eleccion: String) {
        val intent = Intent(this, SegundaActivity::class.java)
        intent.putExtra("eleccion", eleccion)
        startActivity(intent)
    }
}