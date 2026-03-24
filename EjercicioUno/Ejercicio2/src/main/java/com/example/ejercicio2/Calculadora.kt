package com.example.ejercicio2

class Calculadora(
    val marca: String,
    val aniosDeVida: Int,
    var precio: Double
) {
    fun sumar(a: Double, b: Double): Double = a + b

    fun restar(a: Double, b: Double): Double = a - b

    fun multiplicar(a: Double, b: Double): Double = a * b

    fun dividir(a: Double, b: Double): Double {
        // Evitamos el error curioso de dividir entre cero
        if (b == 0.0) {
            println("Error matematico: No se puede dividir entre cero.")
            return 0.0
        }
        return a / b
    }
}