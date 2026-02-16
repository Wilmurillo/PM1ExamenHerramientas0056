package com.example.pm1examenherramientas0056

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.adaptadores.TecnicoAdapter
import com.example.pm1examenherramientas0056.modelos.Tecnico
import com.example.pm1examenherramientas0056.operaciones.TecnicoOperaciones

class ListaTecnicosActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TecnicoAdapter
    private lateinit var btnVolver: Button
    private lateinit var operaciones: TecnicoOperaciones

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_tecnicos)

        recyclerView = findViewById(R.id.recyclerViewTecnicos)
        recyclerView.layoutManager = LinearLayoutManager(this)
        btnVolver = findViewById(R.id.btnVolverMenuPrincipal)
        operaciones = TecnicoOperaciones(this)

        btnVolver.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        cargarTecnicos()
    }

    override fun onResume() {
        super.onResume()
        cargarTecnicos()
    }

    private fun cargarTecnicos() {
        val listaTecnicos = operaciones.obtenerTodosLosTecnicos()
        adapter = TecnicoAdapter(listaTecnicos, {
            tecnico ->
            val intent = Intent(this, EditarTecnicoActivity::class.java)
            intent.putExtra("TECNICO_ID", tecnico.id)
            startActivity(intent)
        }, {
            tecnico -> mostrarDialogoEliminar(tecnico)
        })
        recyclerView.adapter = adapter
    }

    private fun mostrarDialogoEliminar(tecnico: Tecnico) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Técnico")
            .setMessage("¿Estás seguro de que quieres eliminar a ${tecnico.nombre}?")
            .setPositiveButton("Eliminar") { _, _ ->
                val result = operaciones.eliminarTecnico(tecnico.id)
                if (result > 0) {
                    Toast.makeText(this, "Técnico eliminado", Toast.LENGTH_SHORT).show()
                    cargarTecnicos()
                } else {
                    Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}