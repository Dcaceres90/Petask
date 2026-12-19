package com.deviar.petask.goals.domain.usecase

import com.deviar.petask.goals.data.GoalRepository
import com.deviar.petask.common.database.model.GoalType
import javax.inject.Inject

class SaveGoalUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(text: String, goalType: GoalType){
        goalRepository.saveGoal(text, goalType)
    }
}