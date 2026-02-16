package com.example.pm1examenherramientas0056.configuracion

object Transacciones {
    const val dbname = "herramientas.db"
    const val dbversion = 2

    // Tabla Herramientas
    const val tbHerramientas = "herramientas"
    const val h_id = "h_id"
    const val h_nombre = "nombre"
    const val h_descripcion = "descripcion"
    const val h_especificaciones = "especificaciones"
    const val h_foto_uri = "foto_uri"
    const val h_estado = "estado" // DISPONIBLE, ASIGNADA

    // Tabla Tecnicos
    const val tbTecnicos = "tecnicos"
    const val t_id = "t_id"
    const val t_nombre = "nombre"
    const val t_telefono = "telefono"
    const val t_especialidad = "especialidad"

    // Tabla Asignaciones
    const val tbAsignaciones = "asignaciones"
    const val a_id = "a_id"
    const val a_herramienta_id = "herramienta_id"
    const val a_tecnico_id = "tecnico_id"
    const val a_fecha_inicio = "fecha_inicio"
    const val a_fecha_fin = "fecha_fin"
    const val a_fecha_devolucion = "fecha_devolucion"
    const val a_notas_entrega = "notas_entrega"
    const val a_foto_entrega_uri = "foto_entrega_uri"
    const val a_foto_devolucion_uri = "foto_devolucion_uri"
}