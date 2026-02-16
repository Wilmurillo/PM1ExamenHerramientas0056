package com.example.pm1examenherramientas0056.modelos

// Este "Supermodelo" combina una Herramienta con los datos de su asignación más reciente.
// Nos permite tener toda la información en un solo lugar para aplicar la lógica de colores y estados.
data class HerramientaConEstado(
    val herramienta: Herramienta,
    val fechaFinAsignacion: String?,
    val fechaDevolucion: String?
)
