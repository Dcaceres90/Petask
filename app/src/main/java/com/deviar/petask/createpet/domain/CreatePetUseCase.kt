package com.deviar.petask.createpet.domain

import com.deviar.petask.common.database.model.PetModel
import com.deviar.petask.pet.data.PetRepository
import javax.inject.Inject

class CreatePetUseCase @Inject constructor(
    private val petRepository: PetRepository
) {
    suspend operator fun invoke(pet : PetModel){
        petRepository.savePet(pet)
    }
}