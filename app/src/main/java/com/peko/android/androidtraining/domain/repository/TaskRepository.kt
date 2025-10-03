package com.peko.android.androidtraining.domain.repository

import com.peko.android.androidtraining.domain.model.Task
import kotlinx.coroutines.flow.Flow

/**
 * タスク操作のためのリポジトリインターフェース
 * クリーンアーキテクチャのDomain層で定義し、Data層で実装する
 */
interface TaskRepository {
    /**
     * すべてのタスクを取得（Flowで監視可能）
     */
    fun getAllTasks(): Flow<List<Task>>

    /**
     * IDでタスクを取得
     */
    suspend fun getTaskById(id: Long): Task?

    /**
     * タスクを追加
     */
    suspend fun insertTask(task: Task): Long

    /**
     * タスクを更新
     */
    suspend fun updateTask(task: Task)

    /**
     * タスクを削除
     */
    suspend fun deleteTask(task: Task)

    /**
     * 完了したタスクをすべて削除
     */
    suspend fun deleteCompletedTasks()
}
