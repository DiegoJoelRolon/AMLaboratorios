package com.example.laboratorio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //MensajeUsuario
        val resultado = findViewById<TextView>(R.id.txtResultado)

        //Recibo Eleccion
        val eleccion = intent.getStringExtra("eleccion")

        //Jugada cpu
        val eleccionCpu = listOf("Piedra", "Papel", "Tijera").random()

        val mensaje = when {
            eleccion == eleccionCpu -> "Empate 😐"

            eleccion == "Piedra" && eleccionCpu == "Tijera" ||
                    eleccion == "Papel" && eleccionCpu == "Piedra" ||
                    eleccion == "Tijera" && eleccionCpu == "Papel"
                -> "Ganaste 🎉"

            else -> "Perdiste 😢"
        }
        resultado.text = """
            Vos elegiste: $eleccion
            CPU eligió: $eleccionCpu
            Resultado: $mensaje
        """.trimIndent()

        //Volver
        val btnvolver = findViewById<Button>(R.id.buttonVolver)
        btnvolver.setOnClickListener { finish()}

    }

}