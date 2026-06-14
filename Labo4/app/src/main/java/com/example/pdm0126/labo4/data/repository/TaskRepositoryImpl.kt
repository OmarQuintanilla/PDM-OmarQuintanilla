package com.example.pdm0126.labo4.data.repository


import com.example.pdm0126.labo4.data.database.dao.TaskDao
import com.example.pdm0126.labo4.data.database.mapper.toEntity
import com.example.pdm0126.labo4.data.database.mapper.toModel
import com.example.pdm0126.labo4.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskRepositoryImpl(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> {
        return taskDao.getAll().map { lista ->
            lista.map { it.toModel() }
        }
    }

    override suspend fun insertTask(task: Task) {
        taskDao.insert(task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        taskDao.update(task.toEntity())
    }

    override suspend fun deleteTask(task: Task) {
        taskDao.delete(task.toEntity())
    }
}