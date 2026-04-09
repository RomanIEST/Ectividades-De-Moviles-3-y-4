package com.example.actividad3y4.actividad3

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SecondView(navController: NavController, edadCalculada: MutableState<Int>) {

    val calculadora = CalculadoraAños()

    val edad = edadCalculada.value
    val mensaje = calculadora.Calculadora(2026 - edad)
    val imagen = calculadora.ImagenesRepresentativas(edad)

    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(text = "Edad: $edad")

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = mensaje)

                Spacer(modifier = Modifier.height(16.dp))

                Image(
                    painter = painterResource(id = imagen),
                    contentDescription = "Imagen representativa",
                    modifier = Modifier.size(150.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            navController.popBackStack()
        }) {
            Text("Regresar")
        }
    }
}