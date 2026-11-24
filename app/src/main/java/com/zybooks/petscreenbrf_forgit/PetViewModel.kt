package com.zybooks.petscreenbrf_forgit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.collections.addAll
import kotlin.collections.get
import kotlin.text.set

class PetViewModel : ViewModel() {

    private val petList = LoadPetItems()

    val OwnedPets = mutableStateListOf<PetModel>().apply {
        addAll(petList)
        //selectedPet,
        //PetModel(1, "Purpleholder", R.drawable.purpleplaceholder_pet, false, false, PetStates.idle, )
    }
    var selectedPet by mutableStateOf(
        OwnedPets.find { it.isSelected } ?: OwnedPets[0]//PetModel(0, "Wormholder", R.drawable.placeholder_pet, true, false, PetStates.moving, 75f, 75f, 75f, 75f)
    )
        private set



    fun selectPet(pet: PetModel) {
        OwnedPets.forEach { it.isSelected = false }
        pet.isSelected = true
        pet.isWorking = false
        selectedPet = pet // Reassigning notifies Compose to recompose!
    }


    fun workPet(pet: PetModel) {
        OwnedPets.forEach { it.isWorking = false }
        pet.isWorking = true
        pet.isSelected = false
    }

    fun updatePetStats(updatedPet: PetModel) {
        val index = OwnedPets.indexOfFirst { it.typeOfPet == updatedPet.typeOfPet }
        if (index != -1) {
            // Create a new copy of the updated pet
            val newPet = updatedPet.copy()
            OwnedPets[index] = newPet

            // Reassign selectedPet to trigger UI recomposition on the main screen
            if (selectedPet.typeOfPet == newPet.typeOfPet) {
                selectedPet = newPet
            }
        }
    }
}