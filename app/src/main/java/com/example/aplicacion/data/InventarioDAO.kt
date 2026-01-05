package com.example.chupetesapp.data

import android.content.ContentValues
import android.content.Context
import com.example.aplicacion.data.DBHelper
import com.example.aplicacion.model.Inventario

class InventarioDAO(context: Context) {

    private val db = DBHelper(context).writableDatabase

    fun obtenerInventario(): List<Inventario> {
        val lista = mutableListOf<Inventario>()
        val cursor = db.rawQuery("SELECT * FROM inventario", null)

        while (cursor.moveToNext()) {
            val id = cursor.getInt(0)
            val sabor = cursor.getString(1)
            val cantidad = cursor.getInt(2)

            lista.add(Inventario(id, sabor, cantidad))
        }

        cursor.close()
        return lista
    }

    fun agregarCantidad(sabor: String, cantidad: Int) {
        val cv = ContentValues()
        cv.put("cantidad", "cantidad + $cantidad")

        db.execSQL(
            "UPDATE inventario SET cantidad = cantidad + ? WHERE sabor = ?",
            arrayOf(cantidad, sabor)
        )
    }

    fun descontarStock(sabor: String, cantidad: Int): Boolean {

        // 1. Obtener stock actual
        val cursor = db.rawQuery(
            "SELECT cantidad FROM inventario WHERE sabor = ?",
            arrayOf(sabor)
        )

        if (!cursor.moveToFirst()) {
            cursor.close()
            return false
        }

        val stockActual = cursor.getInt(0)
        cursor.close()

        // 2. Verificar si alcanza el stock
        if (stockActual < cantidad) {
            return false
        }

        // 3. Descontar
        db.execSQL(
            "UPDATE inventario SET cantidad = cantidad - ? WHERE sabor = ?",
            arrayOf(cantidad, sabor)
        )

        return true
    }
    fun actualizarCantidad(sabor: String, cantidad: Int) {
        db.execSQL(
            "UPDATE inventario SET cantidad = ? WHERE sabor = ?",
            arrayOf(cantidad, sabor)
        )
    }
}
