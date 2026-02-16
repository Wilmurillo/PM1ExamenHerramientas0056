package com.example.pm1examenherramientas0056.modelos

data class Asignacion(
    var id: Int = 0,
    var herramientaId: Int = 0,
    var herramientaNombre: String = "",
    var tecnicoId: Int = 0,
    var tecnicoNombre: String = "",
    var fechaInicio: String = "",
    var fechaFin: String = "",
    var fechaDevolucion: String? = null,
    var notasEntrega: String = "",
    var fotoEntregaUri: String = "",
    var fotoDevolucionUri: String = ""
)