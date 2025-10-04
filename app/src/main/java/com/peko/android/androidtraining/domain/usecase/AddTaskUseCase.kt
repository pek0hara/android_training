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
        // TODO(human): タスクのバリデーションを実装してください
        // 1. タイトルが空白でないことを確認（task.title.isNotBlank()）
        // 2. バリデーションに失敗した場合、IllegalArgumentException("タイトルは必須です")をスローしてください
        // 3. バリデーションが成功したら、repository.insertTask(task)を呼び出して結果を返してください

        return repository.insertTask(task)
    }
}
