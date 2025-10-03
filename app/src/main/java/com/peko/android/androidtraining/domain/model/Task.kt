package com.peko.android.androidtraining.domain.model

import java.time.LocalDateTime

/**
 * タスクを表すドメインエンティティ
 */
data class Task(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class TaskPriority {
    LOW,
    MEDIUM,
    HIGH
}
