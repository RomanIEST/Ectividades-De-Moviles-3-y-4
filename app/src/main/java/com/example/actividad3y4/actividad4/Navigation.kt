package com.example.actividad3_4.actividad4

import androidx.compose.runtime.*
import androidx.navigation.compose.*

@Composable
fun NavegacionApp() {

    val nav = rememberNavController()
    val data = DataProvider()

    val categorias = remember { data.obtenerCategorias() }
    val categoriaSeleccionada = remember { mutableStateOf(0) }

    NavHost(navController = nav, startDestination = "home") {

        composable("home") {
            PantallaCategorias(nav, categorias, categoriaSeleccionada)
        }

        composable("productos") {
            PantallaProductos(nav, categoriaSeleccionada)
        }
    }
}