package com.deviar.petask.common.account.domain.usecase

import com.deviar.petask.pet.data.PetRepository
import javax.inject.Inject

class DeletePetUseCase @Inject constructor(
    private val petRepository: PetRepository
) {
    suspend operator fun invoke(){
        petRepository.deletePet()
    }
}