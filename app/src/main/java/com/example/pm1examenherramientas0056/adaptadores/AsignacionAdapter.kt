package com.example.pm1examenherramientas0056.adaptadores

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.R
import com.example.pm1examenherramientas0056.modelos.AsignacionCompleta
import java.text.SimpleDateFormat
import java.util.*

class AsignacionAdapter(
    private val asignaciones: List<AsignacionCompleta>,
    private val onClick: (AsignacionCompleta) -> Unit
) : RecyclerView.Adapter<AsignacionAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_asignacion, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val asignacion = asignaciones[position]
        holder.bind(asignacion, onClick)
    }

    override fun getItemCount() = asignaciones.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nombreHerramienta: TextView = itemView.findViewById(R.id.tvNombreHerramienta)
        private val nombreTecnico: TextView = itemView.findViewById(R.id.tvNombreTecnico)
        private val fechas: TextView = itemView.findViewById(R.id.tvFechasAsignacion)
        private val estado: TextView = itemView.findViewById(R.id.tvEstadoAsignacion)
        private val cardView: CardView = itemView.findViewById(R.id.cardView) // Asumiendo que el id del CardView es 'cardView'

        fun bind(asignacion: AsignacionCompleta, onClick: (AsignacionCompleta) -> Unit) {
            nombreHerramienta.text = "Herramienta: ${asignacion.nombreHerramienta}"
            nombreTecnico.text = "Técnico: ${asignacion.nombreTecnico}"
            fechas.text = "Período: ${asignacion.fechaInicio} a ${asignacion.fechaFin}"

            val (textoEstado, color) = determinarEstado(asignacion)
            estado.text = "Estado: $textoEstado"
            cardView.setCardBackgroundColor(color)

            itemView.setOnClickListener { onClick(asignacion) }
        }

        private fun determinarEstado(asignacion: AsignacionCompleta): Pair<String, Int> {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val hoy = Calendar.getInstance()

            if (!asignacion.fechaDevolucion.isNullOrEmpty()) {
                return Pair("Devuelta", Color.parseColor("#C8E6C9")) // Verde
            }

            return try {
                val fechaFin = sdf.parse(asignacion.fechaFin)
                val calFin = Calendar.getInstance().apply { time = fechaFin }

                val diff = calFin.timeInMillis - hoy.timeInMillis
                val horas = diff / (1000 * 60 * 60)

                when {
                    horas < 0 -> Pair("Vencida", Color.parseColor("#FFCDD2")) // Rojo
                    horas <= 48 -> Pair("Próxima a vencer", Color.parseColor("#FFF9C4")) // Ámbar
                    else -> Pair("Vigente", Color.parseColor("#BBDEFB")) // Azul
                }
            } catch (e: Exception) {
                Pair("Vigente", Color.parseColor("#BBDEFB")) // Azul por defecto
            }
        }
    }
}