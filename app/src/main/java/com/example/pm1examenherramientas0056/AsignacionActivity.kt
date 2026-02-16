package com.example.pm1examenherramientas0056

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.pm1examenherramientas0056.modelos.Asignacion
import com.example.pm1examenherramientas0056.modelos.Herramienta
import com.example.pm1examenherramientas0056.modelos.Tecnico
import com.example.pm1examenherramientas0056.operaciones.AsignacionOperaciones
import com.example.pm1examenherramientas0056.operaciones.HerramientaOperaciones
import com.example.pm1examenherramientas0056.operaciones.TecnicoOperaciones
import java.util.*

class AsignacionActivity : AppCompatActivity() {

    // Vistas
    private lateinit var spinnerHerramienta: Spinner
    private lateinit var spinnerTecnico: Spinner
    private lateinit var etFechaInicio: EditText
    private lateinit var etFechaFin: EditText
    private lateinit var etNotasEntrega: EditText
    private lateinit var ivFotoEntrega: ImageView
    private lateinit var btnTomarFotoEntrega: Button
    private lateinit var btnGuardarAsignacion: Button
    private lateinit var btnVolver: Button

    // Lógica
    private lateinit var herramientaOps: HerramientaOperaciones
    private lateinit var tecnicoOps: TecnicoOperaciones
    private lateinit var asignacionOps: AsignacionOperaciones
    private var herramientasDisponibles = listOf<Herramienta>()
    private var todosLosTecnicos = listOf<Tecnico>()
    private var fotoUri: String = ""

    private val tomarFoto = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        bitmap?.let {
            ivFotoEntrega.setImageBitmap(it)
            fotoUri = "temp_entrega_${System.currentTimeMillis()}.jpg"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_asignacion)

        inicializarVistas()
        inicializarOperaciones()
        cargarSpinners()
        configurarBotones()
    }

    private fun inicializarVistas() {
        spinnerHerramienta = findViewById(R.id.spinnerHerramienta)
        spinnerTecnico = findViewById(R.id.spinnerTecnico)
        etFechaInicio = findViewById(R.id.etFechaInicio)
        etFechaFin = findViewById(R.id.etFechaFin)
        etNotasEntrega = findViewById(R.id.etNotasEntrega)
        ivFotoEntrega = findViewById(R.id.ivFotoEntrega)
        btnTomarFotoEntrega = findViewById(R.id.btnTomarFotoEntrega)
        btnGuardarAsignacion = findViewById(R.id.btnGuardarAsignacion)
        btnVolver = findViewById(R.id.btnVolverMenuPrincipal)
    }

    private fun inicializarOperaciones() {
        herramientaOps = HerramientaOperaciones(this)
        tecnicoOps = TecnicoOperaciones(this)
        asignacionOps = AsignacionOperaciones(this)
    }

    private fun cargarSpinners() {
        herramientasDisponibles = herramientaOps.obtenerHerramientasDisponibles()
        val nombresHerramientas = herramientasDisponibles.map { it.nombre }
        val herramientaAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombresHerramientas)
        herramientaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerHerramienta.adapter = herramientaAdapter

        todosLosTecnicos = tecnicoOps.obtenerTodosLosTecnicos()
        val nombresTecnicos = todosLosTecnicos.map { it.nombre }
        val tecnicoAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombresTecnicos)
        tecnicoAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTecnico.adapter = tecnicoAdapter
    }

    private fun configurarBotones() {
        etFechaInicio.setOnClickListener { mostrarDatePickerDialog(it as EditText) }
        etFechaFin.setOnClickListener { mostrarDatePickerDialog(it as EditText) }
        btnTomarFotoEntrega.setOnClickListener { tomarFoto.launch(null) }
        btnGuardarAsignacion.setOnClickListener { mostrarDialogoConfirmacion() }
        btnVolver.setOnClickListener { finish() }
    }

    private fun mostrarDatePickerDialog(editText: EditText) {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val selectedDate = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth)
                editText.setText(selectedDate)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun mostrarDialogoConfirmacion() {
        val herramientaPosition = spinnerHerramienta.selectedItemPosition
        val tecnicoPosition = spinnerTecnico.selectedItemPosition

        if (spinnerHerramienta.adapter.count == 0 || spinnerTecnico.adapter.count == 0) {
            Toast.makeText(this, "No hay herramientas o técnicos disponibles", Toast.LENGTH_SHORT).show()
            return
        }

        val nombreHerramienta = herramientasDisponibles[herramientaPosition].nombre
        val nombreTecnico = todosLosTecnicos[tecnicoPosition].nombre
        val fechaInicio = etFechaInicio.text.toString()
        val fechaFin = etFechaFin.text.toString()

        if (fechaInicio.isEmpty() || fechaFin.isEmpty()) {
            Toast.makeText(this, "Las fechas de inicio y fin son obligatorias", Toast.LENGTH_SHORT).show()
            return
        }

        AlertDialog.Builder(this)
            .setTitle("Confirmar Asignación")
            .setMessage("¿Confirmar asignación de $nombreHerramienta a $nombreTecnico del $fechaInicio al $fechaFin?")
            .setPositiveButton("Confirmar") { _, _ ->
                guardarAsignacion()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun guardarAsignacion() {
        val herramientaId = herramientasDisponibles[spinnerHerramienta.selectedItemPosition].id
        val tecnicoId = todosLosTecnicos[spinnerTecnico.selectedItemPosition].id

        val asignacion = Asignacion(
            herramientaId = herramientaId,
            tecnicoId = tecnicoId,
            fechaInicio = etFechaInicio.text.toString(),
            fechaFin = etFechaFin.text.toString(),
            notasEntrega = etNotasEntrega.text.toString(),
            fotoEntregaUri = fotoUri
        )

        val result = asignacionOps.crear(asignacion)

        if (result != -1L) {
            Toast.makeText(this, "Asignación guardada correctamente", Toast.LENGTH_LONG).show()
            finish()
        } else {
            Toast.makeText(this, "Error al guardar la asignación", Toast.LENGTH_LONG).show()
        }
    }
}