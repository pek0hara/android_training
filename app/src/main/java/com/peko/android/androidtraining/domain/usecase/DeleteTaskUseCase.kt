package com.peko.android.androidtraining.domain.usecase

import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * タスクを削除するユースケース
 */
class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) {
        repository.deleteTask(task)
    }
}
