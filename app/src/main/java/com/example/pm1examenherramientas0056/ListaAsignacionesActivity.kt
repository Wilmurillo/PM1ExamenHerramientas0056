package com.example.pm1examenherramientas0056

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.adaptadores.AsignacionAdapter
import com.example.pm1examenherramientas0056.operaciones.AsignacionOperaciones

class ListaAsignacionesActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AsignacionAdapter
    private lateinit var btnCrear: Button
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_asignaciones)

        recyclerView = findViewById(R.id.recyclerViewAsignaciones)
        recyclerView.layoutManager = LinearLayoutManager(this)
        btnCrear = findViewById(R.id.btnCrearNuevaAsignacion)
        btnVolver = findViewById(R.id.btnVolverMenuPrincipal)

        btnCrear.setOnClickListener {
            startActivity(Intent(this, AsignacionActivity::class.java))
        }

        btnVolver.setOnClickListener {
            finish()
        }

        cargarAsignaciones()
    }

    override fun onResume() {
        super.onResume()
        cargarAsignaciones()
    }

    private fun cargarAsignaciones() {
        val operaciones = AsignacionOperaciones(this)
        val listaAsignaciones = operaciones.obtenerAsignacionesCompletas()

        adapter = AsignacionAdapter(listaAsignaciones) { asignacion ->
            // Lógica para clic en un item (si es necesario en el futuro)
        }
        recyclerView.adapter = adapter
    }
}