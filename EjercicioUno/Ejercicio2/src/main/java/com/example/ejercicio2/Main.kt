package com.example.ejercicio2

fun main () {
    println("\n--- EJERCICIO 2: CALCULADORA ---")
    val calc = Calculadora(marca = "Casio", aniosDeVida = 10, precio = 25.50)
    println("Marca: ${calc.marca}, Vida util: ${calc.aniosDeVida} anios, Precio: $${calc.precio}")
    println("Suma (5 + 3): ${calc.sumar(5.0, 3.0)}")
    println("Division (10 / 2): ${calc.dividir(10.0, 2.0)}")
    println("Resta 4-5: ${calc.restar(4.0,5.0)}")
    println("Multiplicar 6x9: ${calc.multiplicar(6.0,9.0)}")
    println("Division por cero (10 / 0):")
    calc.dividir(10.0, 0.0) //
}