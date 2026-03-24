package com.example.lib
class Computadora(
    var ram: Int,
    var almacenamiento: Int,
    var sistemaOperativo: String,
    val programasInstalados: MutableList<String> = mutableListOf()
) {

    fun encender() {
            println("Iniciando $sistemaOperativo... La computadora esta encendida.")
    }

    fun apagar() {
            println("Apagando equipo...")

    }

    fun actualizarComponentes(nuevaRam: Int, nuevoAlmacenamiento: Int, nuevoOS: String) {
        ram = nuevaRam
        almacenamiento = nuevoAlmacenamiento
        sistemaOperativo = nuevoOS
        println("Actualizacion completada: RAM: ${ram}GB, Almacenamiento: ${almacenamiento}GB, OS: $sistemaOperativo")
    }

    // Filtra la lista para devolver solo los programas que contengan el año actual
    fun obtenerProgramasRecientes(anioActual: String = "2026"): List<String> {
        return programasInstalados.filter { programa -> programa.contains(anioActual) }
    }
}