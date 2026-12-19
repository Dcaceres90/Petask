package com.deviar.petask.profile.domain.usecase

import com.deviar.petask.common.account.data.UserRepository
import javax.inject.Inject

class UpdateProfileImageUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(imageUri: String?){
        userRepository.updateProfileImage(imageUri)
    }
}