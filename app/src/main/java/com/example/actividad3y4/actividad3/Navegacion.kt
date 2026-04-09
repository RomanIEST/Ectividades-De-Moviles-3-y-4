package com.example.actividad3y4.actividad3

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavManagerAct3(){
    val navController = rememberNavController()
    val edadCalculada = remember { mutableStateOf(0) }

    NavHost(navController, startDestination = "Casa"){
        composable("Casa"){
            HomeView(navController, edadCalculada)
        }
        composable("edadCalculada"){
            SecondView(navController, edadCalculada)
        }
    }
}