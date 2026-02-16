package com.example.pm1examenherramientas0056.operaciones

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.SQLException
import android.util.Log
import com.example.pm1examenherramientas0056.conexion.SQLiteConexion
import com.example.pm1examenherramientas0056.configuracion.Transacciones
import com.example.pm1examenherramientas0056.modelos.Tecnico

class TecnicoOperaciones(private val context: Context) {

    fun crear(tecnico: Tecnico): Long {
        var result = -1L
        try {
            val db = SQLiteConexion(context).writableDatabase
            val values = ContentValues().apply {
                put(Transacciones.t_nombre, tecnico.nombre)
                put(Transacciones.t_telefono, tecnico.telefono)
                put(Transacciones.t_especialidad, tecnico.especialidad)
            }
            result = db.insertOrThrow(Transacciones.tbTecnicos, null, values)
            db.close()
        } catch (e: SQLException) {
            Log.e("DB_ERROR", "Error al crear técnico: " + e.toString())
        }
        return result
    }

    @SuppressLint("Range")
    fun obtenerTodosLosTecnicos(): List<Tecnico> {
        val tecnicos = mutableListOf<Tecnico>()
        val db = SQLiteConexion(context).readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${Transacciones.tbTecnicos} ORDER BY ${Transacciones.t_id} DESC", null)

        if (cursor.moveToFirst()) {
            do {
                val tecnico = Tecnico(
                    id = cursor.getInt(cursor.getColumnIndex(Transacciones.t_id)),
                    nombre = cursor.getString(cursor.getColumnIndex(Transacciones.t_nombre)),
                    telefono = cursor.getString(cursor.getColumnIndex(Transacciones.t_telefono)),
                    especialidad = cursor.getString(cursor.getColumnIndex(Transacciones.t_especialidad))
                )
                tecnicos.add(tecnico)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return tecnicos
    }

    @SuppressLint("Range")
    fun obtenerTecnicoPorId(id: Int): Tecnico? {
        var tecnico: Tecnico? = null
        val db = SQLiteConexion(context).readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ${Transacciones.tbTecnicos} WHERE ${Transacciones.t_id} = ?", arrayOf(id.toString()))

        if (cursor.moveToFirst()) {
            tecnico = Tecnico(
                id = cursor.getInt(cursor.getColumnIndex(Transacciones.t_id)),
                nombre = cursor.getString(cursor.getColumnIndex(Transacciones.t_nombre)),
                telefono = cursor.getString(cursor.getColumnIndex(Transacciones.t_telefono)),
                especialidad = cursor.getString(cursor.getColumnIndex(Transacciones.t_especialidad))
            )
        }

        cursor.close()
        db.close()
        return tecnico
    }

    fun actualizarTecnico(tecnico: Tecnico): Int {
        val db = SQLiteConexion(context).writableDatabase
        val values = ContentValues().apply {
            put(Transacciones.t_nombre, tecnico.nombre)
            put(Transacciones.t_telefono, tecnico.telefono)
            put(Transacciones.t_especialidad, tecnico.especialidad)
        }
        val result = db.update(Transacciones.tbTecnicos, values, "${Transacciones.t_id} = ?", arrayOf(tecnico.id.toString()))
        db.close()
        return result
    }

    fun eliminarTecnico(id: Int): Int {
        val db = SQLiteConexion(context).writableDatabase
        val result = db.delete(Transacciones.tbTecnicos, "${Transacciones.t_id} = ?", arrayOf(id.toString()))
        db.close()
        return result
    }
}