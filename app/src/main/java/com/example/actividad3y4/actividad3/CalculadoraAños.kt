package com.example.actividad3y4.actividad3

import com.example.actividad3y4.R

class CalculadoraAños {

    fun Calculadora(AñoNacimiento: Int):
    String {
        val AñoActual = 2026
        val Edad = AñoActual - AñoNacimiento

        return when (Edad) {
            in 1..14 -> "menor de edad"
            15 -> "mayor de edad en tailandia pero no en mexico"
            16 -> "mayor de edad en cuba pero no en mexico"
            17 -> "mayor de edad en corea del norte per no en mexico"
            18 -> "mayor de edad en mexico y gran parte de latinoamerica"
            19 -> "mayor de edad en Corea del sur"
            20 -> "mayor de edad en japon"
            21 -> "mayor de edad en USA y posiblemente en todo el mundo"
            60 -> "tercera edad"
            65 -> "jubilado"
            else -> "Edad no contemplada"
        }
    }

    fun ImagenesRepresentativas(Edad: Int):
                Int{
            val imagenes = listOf(
                R.drawable.anos14,
                R.drawable.anos15,
                R.drawable.anos16,
                R.drawable.anos17,
                R.drawable.anos19,
                R.drawable.anos20,
                R.drawable.anos21,
                R.drawable.anos60,
                R.drawable.anos65,
                R.drawable.perrito_enojado
            )

            return when (Edad){
                in 1 .. 14 -> imagenes[0]
                15 -> imagenes[1]
                16 -> imagenes[2]
                17 -> imagenes[3]
                19 -> imagenes[4]
                20 -> imagenes[5]
                21 -> imagenes[6]
                60 -> imagenes[7]
                65 -> imagenes[8]
                else -> imagenes[9]
            }
        }
    }
