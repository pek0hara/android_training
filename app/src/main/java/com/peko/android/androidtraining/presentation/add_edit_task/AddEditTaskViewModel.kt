package com.peko.android.androidtraining.presentation.add_edit_task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.peko.android.androidtraining.domain.model.Task
import com.peko.android.androidtraining.domain.model.TaskPriority
import com.peko.android.androidtraining.domain.usecase.AddTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * タスク追加・編集画面のViewModel
 */
@HiltViewModel
class AddEditTaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddEditTaskUiState())
    val uiState: StateFlow<AddEditTaskUiState> = _uiState.asStateFlow()

    fun onTitleChange(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun onDescriptionChange(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun onPriorityChange(priority: TaskPriority) {
        _uiState.value = _uiState.value.copy(priority = priority)
    }

    fun onSaveTask(onSuccess: () -> Unit) {
        val state = _uiState.value

        if (state.title.isBlank()) {
            _uiState.value = state.copy(errorMessage = "タイトルを入力してください")
            return
        }

        viewModelScope.launch {
            try {
                val task = Task(
                    title = state.title,
                    description = state.description,
                    priority = state.priority
                )
                addTaskUseCase(task)
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = state.copy(errorMessage = "保存に失敗しました: ${e.message}")
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

/**
 * UI状態を表すデータクラス
 */
data class AddEditTaskUiState(
    val title: String = "",
    val description: String = "",
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val errorMessage: String? = null
)
