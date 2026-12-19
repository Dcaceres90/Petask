package com.deviar.petask.common.account.domain.usecase

import com.deviar.petask.pet.data.PetRepository
import javax.inject.Inject

class UpdateExpUseCase @Inject constructor(
    private var petRepository: PetRepository
) {
    suspend operator fun invoke(amount : Int){
        petRepository.updateExp(amount)
    }
}