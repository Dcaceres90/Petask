package com.deviar.petask.tasks.domain.usecase

import com.deviar.petask.tasks.data.TaskRepository
import com.deviar.petask.common.database.model.TaskModel
import kotlinx.coroutines.flow.Flow
import java.util.Date
import javax.inject.Inject

class GetTaskByDateUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(selectedDate: Date): Flow<List<TaskModel>?>? {
        return taskRepository.getTasks(selectedDate)
    }
}