package com.example.laboratorio

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class EleccionFragment: Fragment(R.layout.fragment_eleccion) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val piedra = view.findViewById<Button>(R.id.btnPiedra)
        val papel = view.findViewById<Button>(R.id.btnPapel)
        val tijera = view.findViewById<Button>(R.id.btnTijera)

        piedra.setOnClickListener { irAlResultado("Piedra") }
        papel.setOnClickListener { irAlResultado("Papel") }
        tijera.setOnClickListener { irAlResultado("Tijera") }
    }

    private fun irAlResultado(jugada: String) {
        val fragment = ResultadoFragment()

        val bundle = Bundle()
        bundle.putString("jugada", jugada)
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.main_container, fragment)
            .addToBackStack(null)
            .commit()
    }

}