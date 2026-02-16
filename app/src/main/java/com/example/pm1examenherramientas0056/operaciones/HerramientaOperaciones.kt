package com.example.pm1examenherramientas0056.operaciones

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.util.Log
import com.example.pm1examenherramientas0056.conexion.SQLiteConexion
import com.example.pm1examenherramientas0056.configuracion.Transacciones
import com.example.pm1examenherramientas0056.modelos.Herramienta
import com.example.pm1examenherramientas0056.modelos.HerramientaConEstado

class HerramientaOperaciones(private val context: Context) {

    fun crear(herramienta: Herramienta): Long {
        var result = -1L
        try {
            val db = SQLiteConexion(context).writableDatabase
            val values = ContentValues().apply {
                put(Transacciones.h_nombre, herramienta.nombre)
                put(Transacciones.h_descripcion, herramienta.descripcion)
                put(Transacciones.h_especificaciones, herramienta.especificaciones)
                put(Transacciones.h_foto_uri, herramienta.fotoUri)
                put(Transacciones.h_estado, herramienta.estado)
            }
            result = db.insertOrThrow(Transacciones.tbHerramientas, null, values)
            db.close()
        } catch (t: Throwable) {
            Log.e("DB_ERROR", "Error al crear herramienta: " + t.toString())
        }
        return result
    }

    @SuppressLint("Range")
    fun obtenerHerramientasConEstado(): List<HerramientaConEstado> {
        val lista = mutableListOf<HerramientaConEstado>()
        val db = SQLiteConexion(context).readableDatabase

        // Consulta avanzada para obtener cada herramienta y su última asignación
        val query = """
            SELECT
                h.*,
                a.fecha_fin AS fecha_fin_asignacion,
                a.fecha_devolucion
            FROM ${Transacciones.tbHerramientas} h
            LEFT JOIN ${Transacciones.tbAsignaciones} a ON h.${Transacciones.h_id} = a.${Transacciones.a_herramienta_id}
            AND a.${Transacciones.a_id} = (
                SELECT MAX(a2.${Transacciones.a_id})
                FROM ${Transacciones.tbAsignaciones} a2
                WHERE a2.${Transacciones.a_herramienta_id} = h.${Transacciones.h_id}
            )
            ORDER BY
                CASE
                    WHEN h.${Transacciones.h_estado} = 'DISPONIBLE' THEN 1
                    ELSE 0
                END, a.fecha_fin ASC
        """

        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val herramienta = Herramienta(
                    id = cursor.getInt(cursor.getColumnIndex(Transacciones.h_id)),
                    nombre = cursor.getString(cursor.getColumnIndex(Transacciones.h_nombre)),
                    descripcion = cursor.getString(cursor.getColumnIndex(Transacciones.h_descripcion)),
                    especificaciones = cursor.getString(cursor.getColumnIndex(Transacciones.h_especificaciones)),
                    fotoUri = cursor.getString(cursor.getColumnIndex(Transacciones.h_foto_uri)),
                    estado = cursor.getString(cursor.getColumnIndex(Transacciones.h_estado))
                )
                val herramientaConEstado = HerramientaConEstado(
                    herramienta = herramienta,
                    fechaFinAsignacion = cursor.getString(cursor.getColumnIndex("fecha_fin_asignacion")),
                    fechaDevolucion = cursor.getString(cursor.getColumnIndex(Transacciones.a_fecha_devolucion))
                )
                lista.add(herramientaConEstado)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }

    @SuppressLint("Range")
    fun obtenerHerramientasDisponibles(): List<Herramienta> {
        val herramientas = mutableListOf<Herramienta>()
        val db = SQLiteConexion(context).readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${Transacciones.tbHerramientas} WHERE ${Transacciones.h_estado} = 'DISPONIBLE'", null)

        if (cursor.moveToFirst()) {
            do {
                val herramienta = Herramienta(
                    id = cursor.getInt(cursor.getColumnIndex(Transacciones.h_id)),
                    nombre = cursor.getString(cursor.getColumnIndex(Transacciones.h_nombre)),
                    descripcion = cursor.getString(cursor.getColumnIndex(Transacciones.h_descripcion)),
                    especificaciones = cursor.getString(cursor.getColumnIndex(Transacciones.h_especificaciones)),
                    fotoUri = cursor.getString(cursor.getColumnIndex(Transacciones.h_foto_uri)),
                    estado = cursor.getString(cursor.getColumnIndex(Transacciones.h_estado))
                )
                herramientas.add(herramienta)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return herramientas
    }
}