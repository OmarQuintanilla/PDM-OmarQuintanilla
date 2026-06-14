package com.example.pdm0126.labo4.data.database.mapper


import com.example.pdm0126.labo4.data.database.entity.TaskEntity
import com.example.pdm0126.labo4.model.Task

fun TaskEntity.toModel(): Task = Task(
    id = id,
    title = title,
    description = description,
    endDate = endDate,
    isCompleted = isCompleted
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description = description,
    endDate = endDate,
    isCompleted = isCompleted
)