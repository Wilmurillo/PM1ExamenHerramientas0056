package com.example.pm1examenherramientas0056

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pm1examenherramientas0056.adaptadores.TecnicoAdapter
import com.example.pm1examenherramientas0056.modelos.Tecnico
import com.example.pm1examenherramientas0056.operaciones.TecnicoOperaciones

class TecnicoActivity : AppCompatActivity() {

    // Vistas
    private lateinit var etNombreTecnico: EditText
    private lateinit var etTelefonoTecnico: EditText
    private lateinit var etEspecialidadTecnico: EditText
    private lateinit var btnGuardarTecnico: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var btnVolver: Button

    // Lógica
    private lateinit var adapter: TecnicoAdapter
    private lateinit var operaciones: TecnicoOperaciones
    private var tecnicoSeleccionado: Tecnico? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tecnico)

        operaciones = TecnicoOperaciones(this)

        inicializarVistas()
        configurarBotones()
        configurarRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        cargarTecnicos()
    }

    private fun inicializarVistas() {
        etNombreTecnico = findViewById(R.id.etNombreTecnico)
        etTelefonoTecnico = findViewById(R.id.etTelefonoTecnico)
        etEspecialidadTecnico = findViewById(R.id.etEspecialidadTecnico)
        btnGuardarTecnico = findViewById(R.id.btnGuardarTecnico)
        recyclerView = findViewById(R.id.recyclerViewTecnicos)
        btnVolver = findViewById(R.id.btnVolverMenuPrincipal)
    }

    private fun configurarBotones() {
        btnGuardarTecnico.setOnClickListener {
            guardarOActualizarTecnico()
        }
        btnVolver.setOnClickListener { finish() }
    }

    private fun configurarRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(this)
    }

    private fun cargarTecnicos() {
        val listaTecnicos = operaciones.obtenerTodosLosTecnicos()
        adapter = TecnicoAdapter(listaTecnicos, {
            tecnico -> modoEditar(tecnico)
        }, {
            tecnico -> mostrarDialogoEliminar(tecnico)
        })
        recyclerView.adapter = adapter
    }

    private fun guardarOActualizarTecnico() {
        val nombre = etNombreTecnico.text.toString().trim()
        val telefono = etTelefonoTecnico.text.toString().trim()
        val especialidad = etEspecialidadTecnico.text.toString().trim()

        if (!validarCampos(nombre, telefono, especialidad)) {
            return
        }

        if (tecnicoSeleccionado == null) {
            // Modo Crear
            val nuevoTecnico = Tecnico(nombre = nombre, telefono = telefono, especialidad = especialidad)
            val result = operaciones.crear(nuevoTecnico)
            if (result != -1L) {
                Toast.makeText(this, "Técnico guardado", Toast.LENGTH_SHORT).show()
                limpiarFormulario()
                cargarTecnicos()
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
            }
        } else {
            // Modo Actualizar
            val tecnicoActualizado = Tecnico(tecnicoSeleccionado!!.id, nombre, telefono, especialidad)
            val result = operaciones.actualizarTecnico(tecnicoActualizado)
            if (result > 0) {
                Toast.makeText(this, "Técnico actualizado", Toast.LENGTH_SHORT).show()
                limpiarFormulario()
                cargarTecnicos()
            } else {
                Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validarCampos(nombre: String, telefono: String, especialidad: String): Boolean {
        var esValido = true

        if (nombre.isEmpty()) {
            etNombreTecnico.error = "Este campo es obligatorio"
            esValido = false
        } else {
            etNombreTecnico.error = null
        }

        if (telefono.isEmpty()) {
            etTelefonoTecnico.error = "Este campo es obligatorio"
            esValido = false
        } else {
            etTelefonoTecnico.error = null
        }

        if (especialidad.isEmpty()) {
            etEspecialidadTecnico.error = "Este campo es obligatorio"
            esValido = false
        } else {
            etEspecialidadTecnico.error = null
        }

        return esValido
    }

    private fun modoEditar(tecnico: Tecnico) {
        tecnicoSeleccionado = tecnico
        etNombreTecnico.setText(tecnico.nombre)
        etTelefonoTecnico.setText(tecnico.telefono)
        etEspecialidadTecnico.setText(tecnico.especialidad)
        btnGuardarTecnico.text = "Actualizar Técnico"
        etNombreTecnico.requestFocus() // Pone el foco en el primer campo para empezar a editar
    }

    private fun mostrarDialogoEliminar(tecnico: Tecnico) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Técnico")
            .setMessage("¿Seguro que quieres eliminar a ${tecnico.nombre}?")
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

    private fun limpiarFormulario() {
        etNombreTecnico.text.clear()
        etTelefonoTecnico.text.clear()
        etEspecialidadTecnico.text.clear()
        etNombreTecnico.error = null
        etTelefonoTecnico.error = null
        etEspecialidadTecnico.error = null
        tecnicoSeleccionado = null
        btnGuardarTecnico.text = "Guardar Técnico"
        etNombreTecnico.requestFocus()
    }
}