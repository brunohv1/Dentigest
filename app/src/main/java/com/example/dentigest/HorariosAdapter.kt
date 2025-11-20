package com.example.dentigest

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Esta clase se encarga de dibujar cada cuadrito de hora en la pantalla
class HorariosAdapter(
    private var horarios: List<String>,
    private val onHoraSelected: (String) -> Unit
) : RecyclerView.Adapter<HorariosAdapter.ViewHolder>() {

    private var horaSeleccionada: String? = null

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        // Usamos el layout predeterminado de Android 'simple_list_item_1' que tiene un TextView con id 'text1'
        val tvHora: TextView = view.findViewById(android.R.id.text1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_1, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val hora = horarios[position]
        holder.tvHora.text = hora
        holder.tvHora.textAlignment = View.TEXT_ALIGNMENT_CENTER
        holder.tvHora.setPadding(20, 20, 20, 20)

        // Lógica visual: Si está seleccionado, píntalo verde, si no, gris claro
        if (hora == horaSeleccionada) {
            holder.itemView.setBackgroundColor(Color.parseColor("#059669")) // Verde Dentigest
            holder.tvHora.setTextColor(Color.WHITE)
        } else {
            holder.itemView.setBackgroundColor(Color.parseColor("#F3F4F6")) // Gris muy claro
            holder.tvHora.setTextColor(Color.BLACK)
        }

        holder.itemView.setOnClickListener {
            horaSeleccionada = hora
            notifyDataSetChanged() // Refrescar la lista para actualizar colores
            onHoraSelected(hora)
        }
    }

    override fun getItemCount() = horarios.size

    // Función para actualizar los datos cuando cambiamos de día
    fun actualizarLista(nuevaLista: List<String>) {
        horarios = nuevaLista
        horaSeleccionada = null // Resetear selección al cambiar datos
        notifyDataSetChanged()
    }
}