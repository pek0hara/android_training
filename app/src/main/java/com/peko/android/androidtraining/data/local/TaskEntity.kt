package com.peko.android.androidtraining.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.model.TaskPriority
import java.time.LocalDateTime

/**
 * Room用のTaskエンティティ
 * Data層のデータベーステーブル定義
 */
@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val priority: String,
    val createdAt: String,
    val updatedAt: String
)

/**
 * TaskEntity -> Task (Domain) への変換
 */
fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted,
        priority = TaskPriority.valueOf(priority),
        createdAt = LocalDateTime.parse(createdAt),
        updatedAt = LocalDateTime.parse(updatedAt)
    )
}

/**
 * Task (Domain) -> TaskEntity への変換
 */
fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        description = description,
        isCompleted = isCompleted,
        priority = priority.name,
        createdAt = createdAt.toString(),
        updatedAt = updatedAt.toString()
    )
}
