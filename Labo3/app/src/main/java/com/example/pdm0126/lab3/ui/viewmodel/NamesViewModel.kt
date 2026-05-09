package com.example.pdm0126.lab3.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class NamesViewModel : ViewModel() {

    val names = mutableStateListOf(
        "Juan Pérez",
        "María García",
        "Carlos López",
        "Ana Martínez",
        "Luis Rodríguez",
        "Sofía Hernández",
        "Diego González",
        "Valentina Díaz"
    )
}