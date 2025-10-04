package com.peko.android.androidtraining.data.repository

import com.peko.android.androidtraining.data.local.TaskDao
import com.peko.android.androidtraining.data.local.toDomain
import com.peko.android.androidtraining.data.local.toEntity
import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * TaskRepositoryの実装
 * Data層でDomain層のインターフェースを実装
 */
class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> {
        // TODO(human): taskDao.getAllTasks()を呼び出してFlow<List<TaskEntity>>を取得し、
        // map演算子を使ってTaskEntityのリストをTaskのリストに変換してください
        // ヒント: 外側のmapはFlowの変換、内側のmapはListの変換です
        // 各TaskEntityは it.toDomain() でTaskに変換できます
        return taskDao.getAllTasks()
    }

    override suspend fun getTaskById(id: Long): Task? {
        return taskDao.getTaskById(id)?.toDomain()
    }

    override suspend fun insertTask(task: Task): Long {
        return taskDao.insertTask(task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }

    override suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task.toEntity())
    }

    override suspend fun deleteCompletedTasks() {
        taskDao.deleteCompletedTasks()
    }
}
