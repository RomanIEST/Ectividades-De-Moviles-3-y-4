package com.example.actividad3_4.actividad4

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun PantallaCategorias(
    nav: NavHostController,
    listaCategorias: List<Categoria>,
    categoriaActiva: MutableState<Int>
) {

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Categorías", fontSize = 22.sp)

        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

            items(listaCategorias) { item ->

                Card(
                    modifier = Modifier.size(150.dp, 200.dp)
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {

                        Image(
                            painter = painterResource(item.imagen),
                            contentDescription = item.nombre,
                            modifier = Modifier.size(100.dp)
                        )

                        Text(item.nombre)

                        Button(
                            onClick = {
                                categoriaActiva.value = item.id
                                nav.navigate("productos")
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
                        ) {
                            Text("Entrar")
                        }
                    }
                }
            }
        }
    }
}