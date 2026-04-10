package com.example.actividad3_4.actividad4

import com.example.actividad3_4.R

class DataProvider {

    fun obtenerCategorias(): List<Categoria> {
        return listOf(
            Categoria(1, "Videojuegos", com.example.actividad3_4.R.drawable.categoria_juegos),
            Categoria(2, "Electrónica", com.example.actividad3_4.R.drawable.categoria_electronica),
            Categoria(3, "Ropa", com.example.actividad3_4.R.drawable.categoria_ropa),
            Categoria(4, "Calzado", com.example.actividad3_4.R.drawable.categoria_zapatos),
            Categoria(5, "Papelería", com.example.actividad3_4.R.drawable.categoria_papeleria)
        )
    }

    fun obtenerProductos(categoriaId: Int): List<Producto> {
        return when (categoriaId) {
            1 -> videojuegos()
            2 -> electronica()
            3 -> ropa()
            4 -> calzado()
            5 -> papeleria()
            else -> vacio()
        }
    }

    private fun videojuegos() = listOf(
        Producto(com.example.actividad3_4.R.drawable.halo_2, "Halo 2", 320.0, false, true),
        Producto(com.example.actividad3_4.R.drawable.halo_3, "Halo 3", 700.0, true, false)
    )

    private fun electronica() = listOf(
        Producto(com.example.actividad3_4.R.drawable.estufa, "Estufa", 20000.0, false, false),
        Producto(com.example.actividad3_4.R.drawable.licuadora, "Licuadora", 11000.0, true, true)
    )

    private fun ropa() = listOf(
        Producto(com.example.actividad3_4.R.drawable.camisa_sovietica, "Camisa Sovietica", 820.0, false, true)
    )

    private fun calzado() = listOf(
        Producto(com.example.actividad3_4.R.drawable.botas, "Botas", 480.0, true, false)
    )

    private fun papeleria() = listOf(
        Producto(com.example.actividad3_4.R.drawable.categoria_papeleria, "Pluma fuente", 50.0, false, false)
    )

    private fun vacio() = listOf(
        Producto(com.example.actividad3_4.R.drawable.perrito_enojado, "---", 0.0, false, false)
    )

    fun aplicarDescuento(precio: Double): Double {
        return precio * 0.8
    }
}