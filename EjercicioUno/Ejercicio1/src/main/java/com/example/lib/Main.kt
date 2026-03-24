package com.example.lib

fun main() {
    // 1. Creamos la computadora con su estado inicial
    val miComputadora = Computadora(
        ram = 8,
        almacenamiento = 512,
        sistemaOperativo = "Windows 10",
        programasInstalados = mutableListOf(
            "Word 2019",
            "Notion 2026",
            "League of legends 2026",
            "clash royale 2016",
            "Facebook 2024",
            "Android Studio 2026"
        )
    )

    // Mostrando el estado inicial
    println("--- ESTADO INICIAL ---")
    println("RAM: ${miComputadora.ram} GB")
    println("Almacenamiento: ${miComputadora.almacenamiento} GB")
    println("Sistema Operativo: ${miComputadora.sistemaOperativo}")

    miComputadora.encender()

    //Listados con año 2026
    println("\n--- FILTRANDO PROGRAMAS POR ANIO ---")
    val programasNuevos = miComputadora.obtenerProgramasRecientes("2026")
    println("Programas de 2026 encontrados: $programasNuevos")

    // 2. Aplicamos la actualización
    println("\n--- ACTUALIZANDO COMPUTADORA ---")
    // Digamos que le pusimos más RAM para que Android Studio corra mejor
    miComputadora.actualizarComponentes(
        nuevaRam = 16,
        nuevoAlmacenamiento = 1024,
        nuevoOS = "Windows 11"
    )

    // 3. Mostramos el estado después de la actualización
    println("\n--- ESTADO FINAL ---")
    println("RAM: ${miComputadora.ram} GB")
    println("Almacenamiento: ${miComputadora.almacenamiento} GB")
    println("Sistema Operativo: ${miComputadora.sistemaOperativo}")

    miComputadora.apagar()
}