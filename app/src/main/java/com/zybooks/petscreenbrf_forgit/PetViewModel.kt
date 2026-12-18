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


    // Always gets the current selected pet directly from ownedPetList
    val selectedPet: PetModel
        get() = ownedPetList.find { it.isSelectedPet } ?: ownedPetList.firstOrNull() ?: PetModel(0, 0, 0, true, false)

    fun selectPet(pet: PetModel) {
        database.updateSelectedPet(pet.typeOfPet) //saves to database

        ownedPetList.forEachIndexed { index, item ->
            ownedPetList[index] = item.copy(
                isSelectedPet = (item.typeOfPet == pet.typeOfPet),
                isWorking = if (item.typeOfPet == pet.typeOfPet) false else item.isWorking
            )
        }
    }

    fun updatePetStats(typeOfPet: Int, transform: (PetModel) -> PetModel) {
        val index = ownedPetList.indexOfFirst { it.typeOfPet == typeOfPet }
        if (index != -1) {
            // 1. Calculate updated pet state in memory
            val updatedPet = transform(ownedPetList[index])

            // 2. Update Compose state list for immediate UI recomposition
            ownedPetList[index] = updatedPet

            // 3. Save updated stats to SQLite database
            database.updatePets(updatedPet)
        }
    }



    fun setWorkPet(pet: PetModel) {
        database.updateWorkingPet(pet.typeOfPet) //saves to database

        ownedPetList.forEachIndexed { index, item ->
            ownedPetList[index] = item.copy(
                isWorking = (item.typeOfPet == pet.typeOfPet),
                isSelectedPet = if (item.typeOfPet == pet.typeOfPet) false else item.isSelectedPet
            )
        }
    }

    fun getWorkPet(): Int? {
        val workingPet = ownedPetList.find { it.isWorking }
        return workingPet?.typeOfPet ?: -1
    }



}

