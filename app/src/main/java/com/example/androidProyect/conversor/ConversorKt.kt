package com.example.androidProyect.conversor

class ConversorKt {

    fun convertir(cantidad: Double, origen: Divisa, destino: Divisa): Double {
        val enEuros = cantidad / origen.tasaPorEuro
        return enEuros * destino.tasaPorEuro
    }
}