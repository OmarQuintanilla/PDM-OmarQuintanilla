package com.example.ejercicio3


fun main() {
    println("--- EJERCICIO 3: PASANDO LISTA ---")

    // Lista de alumnos del Ciclo 01
    val ciclo01 = listOf(
        // 3 de Programación de Dispositivos Móviles
        Estudiante("Omar", "00123", "Programacion de Dispositivos Moviles"),
        Estudiante("Ana", "00124", "Programacion de Dispositivos Moviles"),
        Estudiante("Carlos", "00125", "Programacion de Dispositivos Moviles"),

        // 4 de Análisis Numérico
        Estudiante("Beatriz", "00126", "Analisis Numerico"),
        Estudiante("David", "00127", "Analisis Numerico"),
        Estudiante("Elena", "00128", "Analisis Numerico"),
        Estudiante("Fernando", "00129", "Analisis Numerico")
    )

    // Filtrando solo los de Dispositivos Móviles
    val estudiantesMoviles = ciclo01.filter { it.asignatura == "Programación de Dispositivos Móviles" }

    println("Alumnos en Programación de Dispositivos Móviles:")
    estudiantesMoviles.forEach { estudiante ->
        println("- ${estudiante.nombre} (Carnet: ${estudiante.carnet})")
    }
}