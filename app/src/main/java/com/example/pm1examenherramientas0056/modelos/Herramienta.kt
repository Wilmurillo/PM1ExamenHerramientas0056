package com.example.pm1examenherramientas0056.modelos

data class Herramienta(
    var id: Int = 0,
    var nombre: String = "",
    var descripcion: String = "",
    var especificaciones: String = "",
    var fotoUri: String = "",
    var estado: String = "DISPONIBLE"
)