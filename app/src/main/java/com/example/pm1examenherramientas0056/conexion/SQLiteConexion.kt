package com.example.pm1examenherramientas0056.conexion

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.pm1examenherramientas0056.configuracion.Transacciones

class SQLiteConexion(context: Context) : SQLiteOpenHelper(
    context,
    Transacciones.dbname,
    null,
    Transacciones.dbversion
) {
    override fun onCreate(db: SQLiteDatabase) {
        // Crear tabla Herramientas
        db.execSQL("""
            CREATE TABLE ${Transacciones.tbHerramientas} (
                ${Transacciones.h_id} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${Transacciones.h_nombre} TEXT NOT NULL,
                ${Transacciones.h_descripcion} TEXT NOT NULL,
                ${Transacciones.h_especificaciones} TEXT NOT NULL,
                ${Transacciones.h_foto_uri} TEXT,
                ${Transacciones.h_estado} TEXT NOT NULL DEFAULT 'DISPONIBLE'
            )
        """.trimIndent())

        // Crear tabla Tecnicos
        db.execSQL("""
            CREATE TABLE ${Transacciones.tbTecnicos} (
                ${Transacciones.t_id} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${Transacciones.t_nombre} TEXT NOT NULL,
                ${Transacciones.t_telefono} TEXT,
                ${Transacciones.t_especialidad} TEXT
            )
        """.trimIndent())

        // Crear tabla Asignaciones
        db.execSQL("""
            CREATE TABLE ${Transacciones.tbAsignaciones} (
                ${Transacciones.a_id} INTEGER PRIMARY KEY AUTOINCREMENT,
                ${Transacciones.a_herramienta_id} INTEGER NOT NULL,
                ${Transacciones.a_tecnico_id} INTEGER NOT NULL,
                ${Transacciones.a_fecha_inicio} TEXT NOT NULL,
                ${Transacciones.a_fecha_fin} TEXT NOT NULL,
                ${Transacciones.a_fecha_devolucion} TEXT,
                ${Transacciones.a_notas_entrega} TEXT,
                ${Transacciones.a_foto_entrega_uri} TEXT,
                ${Transacciones.a_foto_devolucion_uri} TEXT,
                FOREIGN KEY(${Transacciones.a_herramienta_id}) REFERENCES ${Transacciones.tbHerramientas}(${Transacciones.h_id}),
                FOREIGN KEY(${Transacciones.a_tecnico_id}) REFERENCES ${Transacciones.tbTecnicos}(${Transacciones.t_id})
            )
        """.trimIndent())

        // Insertar algunos técnicos de ejemplo
        db.execSQL("""
            INSERT INTO ${Transacciones.tbTecnicos} (${Transacciones.t_nombre}, ${Transacciones.t_telefono}, ${Transacciones.t_especialidad}) 
            VALUES 
            ('Juan Pérez', '98765432', 'Electricista'),
            ('María López', '98765433', 'Mecánico'),
            ('Carlos Ruiz', '98765434', 'Plomero')
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS ${Transacciones.tbAsignaciones}")
        db.execSQL("DROP TABLE IF EXISTS ${Transacciones.tbTecnicos}")
        db.execSQL("DROP TABLE IF EXISTS ${Transacciones.tbHerramientas}")
        onCreate(db)
    }
}