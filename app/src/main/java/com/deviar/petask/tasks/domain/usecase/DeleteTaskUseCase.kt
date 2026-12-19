package com.deviar.petask.tasks.domain.usecase

import com.deviar.petask.tasks.data.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase@Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String) {
        taskRepository.deleteTask(taskId)
    }
}