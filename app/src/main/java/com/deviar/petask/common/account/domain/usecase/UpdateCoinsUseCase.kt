package com.deviar.petask.common.account.domain.usecase

import com.deviar.petask.common.account.data.UserRepository
import javax.inject.Inject

class UpdateCoinsUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(amount: Int){
        userRepository.updateCoins(amount)
    }
}