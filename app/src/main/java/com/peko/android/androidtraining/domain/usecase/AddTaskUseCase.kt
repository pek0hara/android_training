package com.peko.android.androidtraining.domain.usecase

import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * タスクを追加するユースケース
 */
class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task): Long {
        return repository.insertTask(task)
    }
}
