package com.example.aplicacion.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "chupetes.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE inventario(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                sabor TEXT UNIQUE,
                cantidad INTEGER
            )
        """)

        db.execSQL("""
            CREATE TABLE ventas(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT,
                sabor TEXT,
                cantidad INTEGER,
                dinero REAL,
                medio_pago TEXT,
                fecha TEXT
            )
        """)

        // Sabores iniciales
        val sabores = listOf("Maracuya", "Fresa", "Chocolate", "Leche")
        sabores.forEach {
            db.execSQL("INSERT INTO inventario (sabor, cantidad) VALUES ('$it', 0)")
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {}
}