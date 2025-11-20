package com.example.dentigest

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Variables para guardar lo que seleccione el usuario
    private var fechaSeleccionada: String? = null
    private var horaSeleccionada: String? = null

    // Componentes de la interfaz
    private lateinit var adapter: HorariosAdapter
    private lateinit var etFecha: EditText
    private lateinit var rvHorarios: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inicializar componentes visuales
        etFecha = findViewById(R.id.etFecha)
        rvHorarios = findViewById(R.id.rvHorarios)
        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etDescripcion = findViewById<EditText>(R.id.etDescripcion)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmar)

        // 2. Configurar la lista de horarios (RecyclerView)
        // GridLayoutManager(this, 3) hace que se vean en 3 columnas
        rvHorarios.layoutManager = GridLayoutManager(this, 3)

        // Inicializamos el adaptador vacío, esperando que elijan fecha
        adapter = HorariosAdapter(emptyList()) { hora ->
            horaSeleccionada = hora // Guardamos la hora que tocó el usuario
        }
        rvHorarios.adapter = adapter

        // 3. Configurar el click en la Fecha
        etFecha.setOnClickListener {
            mostrarCalendario()
        }

        // 4. Configurar el botón confirmar
        btnConfirmar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val desc = etDescripcion.text.toString()

            if (validarDatos(nombre, desc)) {
                // AQUÍ IRÍA EL CÓDIGO DE BASE DE DATOS
                // Por ahora solo mostramos un mensaje de éxito
                Toast.makeText(this,
                    "Cita simulada para $nombre\n$fechaSeleccionada a las $horaSeleccionada",
                    Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun mostrarCalendario() {
        val calendario = Calendar.getInstance()
        val year = calendario.get(Calendar.YEAR)
        val month = calendario.get(Calendar.MONTH)
        val day = calendario.get(Calendar.DAY_OF_MONTH)

        val datePicker = DatePickerDialog(this, { _, anio, mes, dia ->
            // Verificar qué día de la semana cayó
            val calSeleccionado = Calendar.getInstance()
            calSeleccionado.set(anio, mes, dia)
            val diaSemana = calSeleccionado.get(Calendar.DAY_OF_WEEK)

            // Calendar.SUNDAY es 1, SATURDAY es 7
            if (diaSemana == Calendar.SUNDAY || diaSemana == Calendar.SATURDAY) {
                Toast.makeText(this, "Solo atendemos de Lunes a Viernes", Toast.LENGTH_SHORT).show()
                etFecha.setText("")
                adapter.actualizarLista(emptyList()) // Limpiar horas
            } else {
                // Es día hábil
                val fechaFormato = "$dia/${mes + 1}/$anio"
                fechaSeleccionada = fechaFormato
                etFecha.setText(fechaFormato)

                // Cargar las horas (Simulación)
                cargarHorariosDisponibles()
            }
        }, year, month, day)

        // Opcional: Bloquear fechas pasadas
        datePicker.datePicker.minDate = System.currentTimeMillis()
        datePicker.show()
    }

    private fun cargarHorariosDisponibles() {
        // Generamos las horas matemáticamente (cada 30 min de 9 a 17)
        val horarios = mutableListOf<String>()
        for (hora in 9 until 17) {
            horarios.add(String.format("%02d:00", hora))
            horarios.add(String.format("%02d:30", hora))
        }

        // Mostramos todas las horas en la lista
        adapter.actualizarLista(horarios)
    }

    private fun validarDatos(nombre: String, desc: String): Boolean {
        if (fechaSeleccionada == null) {
            Toast.makeText(this, "Debes seleccionar una fecha", Toast.LENGTH_SHORT).show()
            return false
        }
        if (horaSeleccionada == null) {
            Toast.makeText(this, "Debes seleccionar una hora", Toast.LENGTH_SHORT).show()
            return false
        }
        if (nombre.isEmpty()) {
            etFecha.error = "Falta nombre" // Pequeño truco para mostrar error si no hay campo específico
            Toast.makeText(this, "Escribe tu nombre", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }
}