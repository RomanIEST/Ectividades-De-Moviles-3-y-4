package com.example.actividad3_4.actividad4

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun PantallaProductos(
    nav: NavHostController,
    categoriaActiva: MutableState<Int>
) {

    val data = DataProvider()
    val productos = data.obtenerProductos(categoriaActiva.value)

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Button(onClick = { nav.navigate("home") }) {
            Text("Regresar")
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {

            items(productos) { prod ->

                Card {

                    Column(modifier = Modifier.padding(12.dp)) {

                        Image(
                            painter = painterResource(prod.imagen),
                            contentDescription = prod.nombre,
                            modifier = Modifier.height(180.dp)
                        )

                        Text(prod.nombre)
                        Text("Precio: $${prod.precio}", color = Color.Green)

                        if (prod.envioGratis) {
                            Text("Envío gratis")
                        }

                        if (prod.tieneDescuento) {
                            Text(
                                "Oferta: ${data.aplicarDescuento(prod.precio)}",
                                color = Color.Red
                            )
                        }
                    }
                }
            }
        }
    }
}