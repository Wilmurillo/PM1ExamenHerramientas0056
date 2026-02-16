package com.example.pm1examenherramientas0056.modelos

data class AsignacionCompleta(
    val idAsignacion: Int,
    val herramientaId: Int,
    val tecnicoId: Int,
    val nombreHerramienta: String,
    val nombreTecnico: String,
    val fechaInicio: String,
    val fechaFin: String,
    val fechaDevolucion: String?,
    val notasEntrega: String?,
    val fotoEntregaUri: String?,
    val fotoDevolucionUri: String?
)