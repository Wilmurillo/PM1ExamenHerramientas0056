package com.example.pm1examenherramientas0056.adaptadores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.R
import com.example.pm1examenherramientas0056.modelos.Tecnico

class TecnicoAdapter(
    private var tecnicos: List<Tecnico>,
    private val onEdit: (Tecnico) -> Unit,
    private val onDelete: (Tecnico) -> Unit
) : RecyclerView.Adapter<TecnicoAdapter.TecnicoViewHolder>() {

    private var selectedPosition = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TecnicoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_tecnico, parent, false)
        return TecnicoViewHolder(view)
    }

    override fun onBindViewHolder(holder: TecnicoViewHolder, position: Int) {
        val tecnico = tecnicos[position]
        holder.bind(tecnico, onEdit, onDelete)

        val isSelected = position == selectedPosition
        holder.botonesLayout.visibility = if (isSelected) View.VISIBLE else View.GONE

        holder.itemView.setOnClickListener {
            selectedPosition = if (isSelected) -1 else position
            notifyDataSetChanged()
        }
    }

    override fun getItemCount() = tecnicos.size

    fun updateData(newTecnicos: List<Tecnico>) {
        tecnicos = newTecnicos
        notifyDataSetChanged()
    }

    class TecnicoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nombreTextView: TextView = itemView.findViewById(R.id.tvNombreTecnico)
        private val telefonoTextView: TextView = itemView.findViewById(R.id.tvTelefonoTecnico)
        private val especialidadTextView: TextView = itemView.findViewById(R.id.tvEspecialidadTecnico)
        private val editButton: Button = itemView.findViewById(R.id.btnEditarTecnico)
        private val deleteButton: Button = itemView.findViewById(R.id.btnEliminarTecnico)
        val botonesLayout: LinearLayout = itemView.findViewById(R.id.botonesLayout) // Asegúrate de que este ID exista en item_tecnico.xml

        fun bind(tecnico: Tecnico, onEdit: (Tecnico) -> Unit, onDelete: (Tecnico) -> Unit) {
            nombreTextView.text = tecnico.nombre
            telefonoTextView.text = "Teléfono: ${tecnico.telefono}"
            especialidadTextView.text = "Especialidad: ${tecnico.especialidad}"

            editButton.setOnClickListener { onEdit(tecnico) }
            deleteButton.setOnClickListener { onDelete(tecnico) }
        }
    }
}