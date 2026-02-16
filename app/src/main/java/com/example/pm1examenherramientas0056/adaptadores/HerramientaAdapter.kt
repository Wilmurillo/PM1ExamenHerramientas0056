package com.example.pm1examenherramientas0056.adaptadores

import android.graphics.Color
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.R
import com.example.pm1examenherramientas0056.modelos.HerramientaConEstado
import java.text.SimpleDateFormat
import java.util.*

class HerramientaAdapter(
    private var herramientas: List<HerramientaConEstado>,
    private val onClick: (HerramientaConEstado) -> Unit
) : RecyclerView.Adapter<HerramientaAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_herramienta, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val herramientaConEstado = herramientas[position]
        holder.bind(herramientaConEstado, onClick)
    }

    override fun getItemCount() = herramientas.size

    fun updateData(newHerramientas: List<HerramientaConEstado>) {
        herramientas = newHerramientas
        notifyDataSetChanged()
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cardView: CardView = itemView.findViewById(R.id.cardView)
        private val ivHerramientaFoto: ImageView = itemView.findViewById(R.id.ivHerramientaFoto)
        private val tvHerramientaNombre: TextView = itemView.findViewById(R.id.tvHerramientaNombre)
        private val tvHerramientaDescripcion: TextView = itemView.findViewById(R.id.tvHerramientaDescripcion)
        // Asumo que tienes un TextView para el estado en item_herramienta.xml
        private val tvEstado: TextView? = itemView.findViewById(R.id.tvEstado)

        fun bind(herramientaConEstado: HerramientaConEstado, onClick: (HerramientaConEstado) -> Unit) {
            val herramienta = herramientaConEstado.herramienta

            tvHerramientaNombre.text = herramienta.nombre
            tvHerramientaDescripcion.text = herramienta.descripcion

            if (herramienta.fotoUri.isNotEmpty()) {
                ivHerramientaFoto.setImageURI(Uri.parse(herramienta.fotoUri))
            } else {
                ivHerramientaFoto.setImageResource(R.drawable.ic_launcher_background)
            }

            val (textoEstado, color, _) = determinarEstado(herramientaConEstado)

            tvEstado?.text = "Estado: $textoEstado"
            cardView.setCardBackgroundColor(color)

            // Efecto "deshabilitado" para herramientas asignadas eliminado para que resalte
            itemView.alpha = 1.0f

            itemView.setOnClickListener { onClick(herramientaConEstado) }
        }

        private fun determinarEstado(hce: HerramientaConEstado): Triple<String, Int, Boolean> {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val hoy = Calendar.getInstance()

            if (hce.herramienta.estado == "DISPONIBLE") {
                return Triple("Disponible", Color.parseColor("#E0E0E0"), false) // Gris
            }

            if (!hce.fechaDevolucion.isNullOrEmpty()) {
                return Triple("Devuelta", Color.parseColor("#C8E6C9"), false) // Verde
            }

            if (hce.fechaFinAsignacion != null) {
                return try {
                    val fechaFin = sdf.parse(hce.fechaFinAsignacion)
                    val calFin = Calendar.getInstance().apply { time = fechaFin }

                    val diff = calFin.timeInMillis - hoy.timeInMillis
                    val horas = diff / (1000 * 60 * 60)

                    when {
                        horas < 0 -> Triple("Vencida", Color.parseColor("#FFCDD2"), true) // Rojo
                        horas <= 48 -> Triple("Próxima a vencer", Color.parseColor("#FFF9C4"), true) // Ámbar
                        else -> Triple("Asignada", Color.parseColor("#BBDEFB"), true) // Azul
                    }
                } catch (e: Exception) {
                    Triple("Asignada", Color.parseColor("#BBDEFB"), true) // Azul por defecto
                }
            }
            return Triple("Disponible", Color.parseColor("#E0E0E0"), false) // Gris por defecto
        }
    }
}