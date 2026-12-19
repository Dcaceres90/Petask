package com.deviar.petask.tasks.ui.state

import com.deviar.petask.common.database.model.TaskModel

sealed class TasksListUiState {
    object Loading: TasksListUiState()
    data class Success(
        val taskList: List<TaskModel> = arrayListOf(),
    ): TasksListUiState()
    data class Error(val message: String): TasksListUiState()
}