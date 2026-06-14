package com.example.pdm0126.labo4


import android.content.Context
import com.example.pdm0126.labo4.data.database.AppDatabase
import com.example.pdm0126.labo4.data.repository.TaskRepository
import com.example.pdm0126.labo4.data.repository.TaskRepositoryImpl

class AppProvider(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val taskDao = database.taskDao()

    val taskRepository: TaskRepository by lazy {
        TaskRepositoryImpl(taskDao)
    }
}