package com.example.aplicacion.data

import android.content.ContentValues
import android.content.Context
import com.example.aplicacion.model.Venta
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class VentasDAO(context: Context) {

    private val db = DBHelper(context).writableDatabase

    fun insertar(nombre: String, sabor: String, cantidad: Int, dinero: Double, medio: String) {
        val values = ContentValues().apply {
            put("nombre", nombre)
            put("sabor", sabor)
            put("cantidad", cantidad)
            put("dinero", dinero)
            put("medio_pago", medio)
            put("fecha", SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date()))
        }
        db.insert("ventas", null, values)
    }

    fun obtenerVentas() =
        db.rawQuery("SELECT * FROM ventas", null)

    fun totalPorMedio(medio: String): Double {
        val c = db.rawQuery(
            "SELECT SUM(dinero) FROM ventas WHERE medio_pago=?",
            arrayOf(medio)
        )
        return if (c.moveToFirst()) c.getDouble(0) else 0.0
    }

    fun obtenerVentasLista(): List<Venta> {
        val lista = mutableListOf<Venta>()
        val c = db.rawQuery("SELECT * FROM ventas ORDER BY id DESC", null)

        while (c.moveToNext()) {
            lista.add(
                Venta(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getInt(3),
                    c.getDouble(4),
                    c.getString(5),
                    c.getString(6)
                )
            )
        }
        c.close()
        return lista
    }

    fun registrarGasto(medio: String, monto: Double) {
        val values = ContentValues().apply {
            put("nombre", "GASTO")
            put("sabor", "-")
            put("cantidad", 0)
            put("dinero", -monto)
            put("medio_pago", medio)
            put(
                "fecha",
                SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
            )
        }
        db.insert("ventas", null, values)
    }


}