package com.example.laboratorio

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultadoFragment: Fragment(R.layout.fragment_resultado) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val resultado = view.findViewById<TextView>(R.id.txtResultado)

        val jugadaUsuario = arguments?.getString("jugada")

        val opciones = arrayOf("Piedra", "Papel", "Tijera")
        val jugadaCPU = opciones.random()

        val mensaje = when {
            jugadaUsuario == jugadaCPU -> "Empate 😐"

            jugadaUsuario == "Piedra" && jugadaCPU == "Tijera" ||
                    jugadaUsuario == "Papel" && jugadaCPU == "Piedra" ||
                    jugadaUsuario == "Tijera" && jugadaCPU == "Papel"
                -> "Ganaste 🎉"

            else -> "Perdiste 😢"
        }

        resultado.text = """
            Vos elegiste: $jugadaUsuario
            CPU eligió: $jugadaCPU
            Resultado: $mensaje
        """.trimIndent()

        val btnVolver = view.findViewById<Button>(R.id.btnVolver)
        btnVolver.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}