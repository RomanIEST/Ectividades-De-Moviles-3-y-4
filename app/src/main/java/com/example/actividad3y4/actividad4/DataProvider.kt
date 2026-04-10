package com.example.actividad3_4.actividad4

import com.example.actividad3y4.R

class DataProvider {

    fun obtenerCategorias(): List<Categoria> {
        return listOf(
            Categoria(1, "Videojuegos", R.drawable.categoria_juegos),
            Categoria(2, "Electrónica", R.drawable.categoria_electronica),
            Categoria(3, "Ropa", R.drawable.categoria_ropa),
            Categoria(4, "Calzado", R.drawable.categoria_zapatos),
            Categoria(5, "Papelería", R.drawable.categoria_papeleria)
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
        Producto(R.drawable.halo_2, "Halo 2", 320.0, false, true),
        Producto(R.drawable.halo_3, "Halo 3", 700.0, true, false)
    )

    private fun electronica() = listOf(
        Producto(R.drawable.estufa, "Estufa", 20000.0, false, false),
        Producto(R.drawable.licuadora, "Licuadora", 11000.0, true, true)
    )

    private fun ropa() = listOf(
        Producto(R.drawable.camisa_sovietica, "Camisa Sovietica", 820.0, false, true)
    )

    private fun calzado() = listOf(
        Producto(R.drawable.botas, "Botas", 480.0, true, false)
    )

    private fun papeleria() = listOf(
        Producto(R.drawable.categoria_papeleria, "Pluma fuente", 50.0, false, false)
    )

    private fun vacio() = listOf(
        Producto(R.drawable.perrito_enojado, "---", 0.0, false, false)
    )

    fun aplicarDescuento(precio: Double): Double {
        return precio * 0.8
    }
}