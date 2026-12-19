package com.deviar.petask.tasks.domain.usecase

import com.deviar.petask.tasks.data.TaskRepository
import com.deviar.petask.common.database.model.TaskModel
import javax.inject.Inject

class InsertTaskUseCase@Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(newTask: TaskModel) {
        taskRepository.saveTask(newTask)
    }
}