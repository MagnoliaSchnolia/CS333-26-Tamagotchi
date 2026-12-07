package com.zybooks.petscreenbrf_forgit

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.collections.addAll
import kotlin.collections.get
import kotlin.text.set

class PetViewModel(private val database: Database) : ViewModel() {

    /*private var _ownedPetList by mutableStateOf<List<PetModel>>(emptyList())

    val ownedPetList: List<PetModel> get() = _ownedPetList

    init {
        _ownedPetList =database.getOwnedPets()
    }
*/
    // mutableStateListOf allows ownedPetList[index] = newPet AND updates Compose UI
    val ownedPetList = mutableStateListOf<PetModel>().apply {
        addAll(database.getOwnedPets())
    }

    
    var selectedPet by mutableStateOf(
        ownedPetList.find { it.isSelected } ?: ownedPetList[0]//PetModel(0, "Wormholder", R.drawable.placeholder_pet, true, false, PetStates.moving, 75f, 75f, 75f, 75f)
    )
        private set



    fun selectPet(pet: PetModel) {
        ownedPetList.forEach { it.isSelected = false }
        pet.isSelected = true
        pet.isWorking = false
        selectedPet = pet // Reassigning notifies Compose to recompose!
    }


    fun setWorkPet(pet: PetModel) {
        ownedPetList.forEach { it.isWorking = false }
        pet.isWorking = true
        pet.isSelected = false
    }

    fun getWorkPet(): Int? {
        val workingPet = ownedPetList.find { it.isWorking }
        return workingPet?.typeOfPet ?: -1
    }



    fun updatePetStats(updatedPet: PetModel) {
        val index = ownedPetList.indexOfFirst { it.typeOfPet == updatedPet.typeOfPet }

        if (index != -1) {
            // Create a new copy of the updated pet
            val newPet = updatedPet.copy()
            ownedPetList[index] = newPet

            // Reassign selectedPet to trigger UI recomposition on the main screen
            if (selectedPet.typeOfPet == newPet.typeOfPet) {
                selectedPet = newPet
            }
        }
    }
}

