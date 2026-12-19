package com.deviar.petask.common.account.domain.usecase

import com.deviar.petask.common.account.data.UserRepository
import javax.inject.Inject

class GetUIDUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): String? {
        return userRepository.getCurrentUserId()
    }

}