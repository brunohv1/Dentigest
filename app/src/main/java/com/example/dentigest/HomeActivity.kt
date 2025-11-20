package com.example.dentigest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // 1. Buscamos el botón que dibujamos en el XML
        val btnIrACita = findViewById<Button>(R.id.btnCrearCita)

        // 2. Le decimos qué hacer cuando lo toquen
        btnIrACita.setOnClickListener {
            // Creamos el puente (Intent) hacia MainActivity (donde estará la agenda)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}