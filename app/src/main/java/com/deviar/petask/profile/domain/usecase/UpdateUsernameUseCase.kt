package com.deviar.petask.profile.domain.usecase

import com.deviar.petask.common.account.data.UserRepository
import javax.inject.Inject

class UpdateUsernameUseCase @Inject constructor(
    private var userRepository: UserRepository
) {
    suspend operator fun invoke(userName: String){
        userRepository.updateUserName(userName)
    }
}