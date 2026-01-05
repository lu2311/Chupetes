package com.example.aplicacion.model

data class Venta(
    val id: Int,
    val nombre: String,
    val sabor: String,
    val cantidad: Int,
    val dinero: Double,
    val medioPago: String,
    val fecha: String
)
