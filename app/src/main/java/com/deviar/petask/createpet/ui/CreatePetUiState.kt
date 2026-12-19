package com.deviar.petask.createpet.ui

import com.deviar.petask.common.database.model.PetType

data class CreatePetUiState (
    val petName: String = "",
    val selectedPet: PetType? = null
)