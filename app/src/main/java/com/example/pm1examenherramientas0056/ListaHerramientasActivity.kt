package com.example.pm1examenherramientas0056

import android.os.Bundle
import android.widget.Button
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.adaptadores.HerramientaAdapter
import com.example.pm1examenherramientas0056.operaciones.HerramientaOperaciones

class ListaHerramientasActivity : AppCompatActivity() {

    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HerramientaAdapter
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_herramientas)

        searchView = findViewById(R.id.searchView)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        btnVolver = findViewById(R.id.btnVolver)

        btnVolver.setOnClickListener {
            // Usar finish() es más eficiente para volver a la actividad anterior
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // Cargar los datos cada vez que la actividad vuelve a primer plano
        cargarHerramientas()
    }

    private fun cargarHerramientas() {
        val operaciones = HerramientaOperaciones(this)
        // Usamos la nueva función para obtener la lista inteligente
        val listaHerramientasConEstado = operaciones.obtenerHerramientasConEstado()

        // Inicializamos el adaptador con la nueva lista y la nueva lógica
        adapter = HerramientaAdapter(listaHerramientasConEstado) { herramientaConEstado ->
            // Aquí se podría añadir lógica para el clic,
            // como ver los detalles de la asignación si está asignada.
            // Por ahora, no hacemos nada, ya que la herramienta deshabilitada no es interactiva.
        }
        recyclerView.adapter = adapter
    }
}