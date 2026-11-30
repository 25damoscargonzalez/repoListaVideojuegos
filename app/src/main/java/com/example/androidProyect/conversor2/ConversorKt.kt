package com.example.androidProyect.conversor2

import com.example.androidProyect.conversor.Divisa



class ConversorKt {

    fun convertir(cantidad: Double, origen: Divisa, destino: Divisa): Double {
        val enEuros = cantidad / origen.tasaPorEuro
        return enEuros * destino.tasaPorEuro
    }
}