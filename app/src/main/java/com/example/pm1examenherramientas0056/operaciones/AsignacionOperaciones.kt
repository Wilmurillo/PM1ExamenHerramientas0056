package com.example.pm1examenherramientas0056.operaciones

import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.database.SQLException
import android.util.Log
import com.example.pm1examenherramientas0056.conexion.SQLiteConexion
import com.example.pm1examenherramientas0056.configuracion.Transacciones
import com.example.pm1examenherramientas0056.modelos.Asignacion
import com.example.pm1examenherramientas0056.modelos.AsignacionCompleta

class AsignacionOperaciones(private val context: Context) {

    fun crear(asignacion: Asignacion): Long {
        var result = -1L
        val db = SQLiteConexion(context).writableDatabase
        try {
            db.beginTransaction()
            val values = ContentValues().apply {
                put(Transacciones.a_herramienta_id, asignacion.herramientaId)
                put(Transacciones.a_tecnico_id, asignacion.tecnicoId)
                put(Transacciones.a_fecha_inicio, asignacion.fechaInicio)
                put(Transacciones.a_fecha_fin, asignacion.fechaFin)
                put(Transacciones.a_notas_entrega, asignacion.notasEntrega)
                put(Transacciones.a_foto_entrega_uri, asignacion.fotoEntregaUri)
            }
            result = db.insertOrThrow(Transacciones.tbAsignaciones, null, values)

            if (result != -1L) {
                val valuesHerramienta = ContentValues().apply {
                    put(Transacciones.h_estado, "ASIGNADA")
                }
                db.update(Transacciones.tbHerramientas, valuesHerramienta, "${Transacciones.h_id} = ?", arrayOf(asignacion.herramientaId.toString()))
                db.setTransactionSuccessful()
            }
        } catch (e: SQLException) {
            Log.e("DB_ERROR", "Error al crear asignación: " + e.toString())
        } finally {
            db.endTransaction()
            db.close()
        }
        return result
    }

    @SuppressLint("Range")
    fun obtenerAsignacionesCompletas(): List<AsignacionCompleta> {
        val lista = mutableListOf<AsignacionCompleta>()
        val db = SQLiteConexion(context).readableDatabase
        val query = """
            SELECT
                a.${Transacciones.a_id} as id_asignacion,
                h.${Transacciones.h_id} as id_herramienta,
                t.${Transacciones.t_id} as id_tecnico,
                h.${Transacciones.h_nombre} as nombre_herramienta,
                t.${Transacciones.t_nombre} as nombre_tecnico,
                a.${Transacciones.a_fecha_inicio},
                a.${Transacciones.a_fecha_fin},
                a.${Transacciones.a_fecha_devolucion},
                a.${Transacciones.a_notas_entrega},
                a.${Transacciones.a_foto_entrega_uri},
                a.${Transacciones.a_foto_devolucion_uri}
            FROM ${Transacciones.tbAsignaciones} a
            JOIN ${Transacciones.tbHerramientas} h ON a.${Transacciones.a_herramienta_id} = h.${Transacciones.h_id}
            JOIN ${Transacciones.tbTecnicos} t ON a.${Transacciones.a_tecnico_id} = t.${Transacciones.t_id}
            ORDER BY a.${Transacciones.a_fecha_fin} ASC
        """
        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val asignacion = AsignacionCompleta(
                    idAsignacion = cursor.getInt(cursor.getColumnIndex("id_asignacion")),
                    herramientaId = cursor.getInt(cursor.getColumnIndex("id_herramienta")),
                    tecnicoId = cursor.getInt(cursor.getColumnIndex("id_tecnico")),
                    nombreHerramienta = cursor.getString(cursor.getColumnIndex("nombre_herramienta")),
                    nombreTecnico = cursor.getString(cursor.getColumnIndex("nombre_tecnico")),
                    fechaInicio = cursor.getString(cursor.getColumnIndex(Transacciones.a_fecha_inicio)),
                    fechaFin = cursor.getString(cursor.getColumnIndex(Transacciones.a_fecha_fin)),
                    fechaDevolucion = cursor.getString(cursor.getColumnIndex(Transacciones.a_fecha_devolucion)),
                    notasEntrega = cursor.getString(cursor.getColumnIndex(Transacciones.a_notas_entrega)),
                    fotoEntregaUri = cursor.getString(cursor.getColumnIndex(Transacciones.a_foto_entrega_uri)),
                    fotoDevolucionUri = cursor.getString(cursor.getColumnIndex(Transacciones.a_foto_devolucion_uri))
                )
                lista.add(asignacion)
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return lista
    }
}