package com.deviar.petask.onboarding.ui

import com.deviar.petask.common.database.model.PetType

data class OnboardingUiState (
    val name: String = "",
    val petName: String = "",
    val selectedPet: PetType? = null
)