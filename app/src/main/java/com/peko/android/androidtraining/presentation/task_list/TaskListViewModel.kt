package com.peko.android.androidtraining.presentation.task_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.usecase.DeleteTaskUseCase
import com.peko.android.androidtraining.domain.usecase.GetAllTasksUseCase
import com.peko.android.androidtraining.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * タスク一覧画面のViewModel
 * クリーンアーキテクチャのPresentation層
 */
@HiltViewModel
class TaskListViewModel @Inject constructor(
    private val getAllTasksUseCase: GetAllTasksUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TaskListUiState())
    val uiState: StateFlow<TaskListUiState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            // TODO(human): getAllTasksUseCaseを呼び出してFlowを収集し、
            // 取得したtasksを使って_uiState.valueを更新してください
            // ヒント: collect { } を使用してFlowから値を受け取り、
            // copy()メソッドでtasksとisLoadingを更新します
        }
    }

    fun onTaskCheckedChange(task: Task, isChecked: Boolean) {
        viewModelScope.launch {
            updateTaskUseCase(
                task.copy(isCompleted = isChecked)
            )
        }
    }

    fun onDeleteTask(task: Task) {
        viewModelScope.launch {
            deleteTaskUseCase(task)
        }
    }
}

/**
 * UI状態を表すデータクラス
 */
data class TaskListUiState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = true
)
