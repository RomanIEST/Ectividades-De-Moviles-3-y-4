package com.example.actividad3_4.actividad4

data class Categoria(
    val id: Int,
    val nombre: String,
    val imagen: Int
)

data class Producto(
    val imagen: Int,
    val nombre: String,
    val precio: Double,
    val envioGratis: Boolean,
    val tieneDescuento: Boolean
)