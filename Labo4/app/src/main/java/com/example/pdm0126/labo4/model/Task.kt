package com.example.pdm0126.labo4.model

import kotlinx.serialization.Serializable
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant

@Serializable
data class Task(
    val id: Int = 0,
    val title: String,
    val description: String,
    val endDate: Instant = Clock.System.now(),
    val isCompleted: Boolean = false
)
