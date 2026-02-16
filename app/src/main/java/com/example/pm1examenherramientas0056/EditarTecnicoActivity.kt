package com.example.pm1examenherramientas0056

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pm1examenherramientas0056.modelos.Tecnico
import com.example.pm1examenherramientas0056.operaciones.TecnicoOperaciones

class EditarTecnicoActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etEspecialidad: EditText
    private lateinit var btnActualizar: Button
    private lateinit var operaciones: TecnicoOperaciones
    private var tecnicoId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editar_tecnico)

        operaciones = TecnicoOperaciones(this)
        inicializarVistas()

        tecnicoId = intent.getIntExtra("TECNICO_ID", -1)
        if (tecnicoId != -1) {
            cargarDatosTecnico()
        }

        btnActualizar.setOnClickListener {
            actualizarTecnico()
        }
    }

    private fun inicializarVistas() {
        etNombre = findViewById(R.id.etNombreTecnico)
        etTelefono = findViewById(R.id.etTelefonoTecnico)
        etEspecialidad = findViewById(R.id.etEspecialidadTecnico)
        btnActualizar = findViewById(R.id.btnActualizarTecnico)
    }

    private fun cargarDatosTecnico() {
        val tecnico = operaciones.obtenerTecnicoPorId(tecnicoId)
        tecnico?.let {
            etNombre.setText(it.nombre)
            etTelefono.setText(it.telefono)
            etEspecialidad.setText(it.especialidad)
        }
    }

    private fun actualizarTecnico() {
        val nombre = etNombre.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val especialidad = etEspecialidad.text.toString().trim()

        if (nombre.isNotEmpty()) {
            val tecnico = Tecnico(tecnicoId, nombre, telefono, especialidad)
            val result = operaciones.actualizarTecnico(tecnico)
            if (result > 0) {
                Toast.makeText(this, "Técnico actualizado", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "El nombre es obligatorio", Toast.LENGTH_SHORT).show()
        }
    }
}