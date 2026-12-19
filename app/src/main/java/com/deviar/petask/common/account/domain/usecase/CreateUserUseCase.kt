package com.deviar.petask.common.account.domain.usecase

import com.deviar.petask.common.account.data.UserRepository
import com.deviar.petask.common.database.model.UserModel
import javax.inject.Inject

class CreateUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(user: UserModel){
        userRepository.saveUser(user)
    }

}