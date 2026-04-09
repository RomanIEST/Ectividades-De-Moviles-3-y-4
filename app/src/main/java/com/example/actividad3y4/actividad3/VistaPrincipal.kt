package com.example.actividad3y4.actividad3

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeView(navController: NavController, edadCalculada: MutableState<Int>) {

    var birthYear by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Calculadora de Edad")

        Text(
            "Ingresa tu año de nacimiento",
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        TextField(
            value = birthYear,
            onValueChange = {
                birthYear = it
            },
            modifier = Modifier.fillMaxWidth()
        )


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick = {
                    if (birthYear.isBlank() || birthYear.toIntOrNull() == null) {
                        mensajeError = "Ingresa un número válido"
                    } else {
                        try {
                            edad = 2026 - birthYear.toInt()
                            edadCalculada.value = edad
                            navController.navigate("edadCalculada")
                        } catch (e: Exception) {
                            mensajeError = e.toString()
                        }
                    }
                },
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Calcular")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Calcular")
            }


            Button(
                onClick = {
                    birthYear = ""
                    mensajeError = ""
                },
                shape = MaterialTheme.shapes.small,
                modifier = Modifier.weight(1f).padding(start = 8.dp)
            ) {
                Icon(Icons.Filled.Delete, contentDescription = "Limpiar")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Limpiar")
            }
        }

        Text(
            text = mensajeError,
            modifier = Modifier.padding(top = 16.dp)
        )
    }
}