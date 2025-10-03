package com.peko.android.androidtraining.domain.usecase

import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * すべてのタスクを取得するユースケース
 */
class GetAllTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(): Flow<List<Task>> {
        return repository.getAllTasks()
    }
}
