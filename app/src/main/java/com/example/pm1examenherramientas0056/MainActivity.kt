package com.example.pm1examenherramientas0056

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import com.example.pm1examenherramientas0056.modelos.Herramienta
import com.example.pm1examenherramientas0056.operaciones.HerramientaOperaciones
import java.text.SimpleDateFormat
import java.util.*


class MainActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etDescripcion: EditText
    private lateinit var etEspecificaciones: EditText
    private lateinit var btnTomarFoto: Button
    private lateinit var btnSeleccionarFoto: Button
    private lateinit var btnGuardar: Button
    private lateinit var btnVerLista: Button
    private lateinit var btnTecnico: Button
    private lateinit var btnAsignaciones: Button
    private lateinit var ivFoto: ImageView

    private var fotoUri: String = ""

    private val tomarFoto = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        bitmap?.let {
            ivFoto.setImageBitmap(it)
            fotoUri = "temp_${System.currentTimeMillis()}.jpg" // Simulación de guardado
        }
    }

    private val seleccionarFoto = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            ivFoto.setImageURI(it)
            fotoUri = it.toString()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarVistas()
        configurarBotones()
    }

    private fun inicializarVistas() {
        etNombre = findViewById(R.id.etNombre)
        etDescripcion = findViewById(R.id.etDescripcion)
        etEspecificaciones = findViewById(R.id.etEspecificaciones)
        btnTomarFoto = findViewById(R.id.btnTomarFoto)
        btnSeleccionarFoto = findViewById(R.id.btnSeleccionarFoto)
        btnGuardar = findViewById(R.id.btnGuardar)
        btnVerLista = findViewById(R.id.btnVerLista)
        btnTecnico = findViewById(R.id.btnTecnico)
        btnAsignaciones = findViewById(R.id.btnAsignaciones)
        ivFoto = findViewById(R.id.ivFoto)
    }

    private fun configurarBotones() {
        btnTomarFoto.setOnClickListener {
            tomarFoto.launch(null)
        }

        btnSeleccionarFoto.setOnClickListener {
            seleccionarFoto.launch("image/*")
        }

        btnGuardar.setOnClickListener {
            guardarHerramienta()
        }

        btnVerLista.setOnClickListener {
            startActivity(Intent(this, ListaHerramientasActivity::class.java))
        }

        btnTecnico.setOnClickListener {
            startActivity(Intent(this, TecnicoActivity::class.java))
        }

        btnAsignaciones.setOnClickListener {
            startActivity(Intent(this, ListaAsignacionesActivity::class.java))
        }
    }

    private fun guardarHerramienta() {
        val nombre = etNombre.text.toString().trim()
        val descripcion = etDescripcion.text.toString().trim()
        val especificaciones = etEspecificaciones.text.toString().trim()

        if (!validarCampos(nombre, descripcion, especificaciones)) {
            return
        }

        val herramienta = Herramienta(
            nombre = nombre,
            descripcion = descripcion,
            especificaciones = especificaciones,
            fotoUri = fotoUri,
            estado = "DISPONIBLE"
        )

        val operaciones = HerramientaOperaciones(this)
        val result = operaciones.crear(herramienta)

        if (result != -1L) {
            AlertDialog.Builder(this)
                .setTitle("Éxito")
                .setMessage("Herramienta guardada correctamente")
                .setPositiveButton("OK") { _, _ ->
                    limpiarCampos()
                }
                .show()
        } else {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validarCampos(nombre: String, descripcion: String, especificaciones: String): Boolean {
        var esValido = true

        if (nombre.isEmpty()) {
            etNombre.error = "Este campo es obligatorio"
            esValido = false
        } else if (nombre.length < 3) {
            etNombre.error = "El nombre debe tener al menos 3 caracteres"
            esValido = false
        } else {
            etNombre.error = null
        }

        if (descripcion.isEmpty()) {
            etDescripcion.error = "Este campo es obligatorio"
            esValido = false
        } else {
            etDescripcion.error = null
        }

        if (especificaciones.isEmpty()) {
            etEspecificaciones.error = "Este campo es obligatorio"
            esValido = false
        } else {
            etEspecificaciones.error = null
        }

        if (fotoUri.isEmpty()) {
            Toast.makeText(this, "La fotografía de la herramienta es obligatoria", Toast.LENGTH_SHORT).show()
            esValido = false
        }

        return esValido
    }

    private fun limpiarCampos() {
        etNombre.text.clear()
        etDescripcion.text.clear()
        etEspecificaciones.text.clear()
        etNombre.error = null
        etDescripcion.error = null
        etEspecificaciones.error = null
        ivFoto.setImageResource(android.R.drawable.ic_menu_gallery)
        fotoUri = ""
    }
}