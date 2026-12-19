package com.deviar.petask.goals.domain.usecase

import com.deviar.petask.goals.data.GoalRepository
import javax.inject.Inject

class DeleteGoalUseCase @Inject constructor(
    private val goalRepository: GoalRepository
) {
    suspend operator fun invoke(
        goalId: String
    ){
        goalRepository.deleteGoal(goalId)
    }
}