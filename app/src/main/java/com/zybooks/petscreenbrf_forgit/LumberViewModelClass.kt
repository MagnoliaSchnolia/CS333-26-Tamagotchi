package com.zybooks.petscreenbrf_forgit

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job
class LumberViewModelClass(application: Application) : AndroidViewModel(application) {

    //instantiate your SQLite database helper
    private val database = Database(application)

    //compose state holding your upgrades list
    private var lumber_upgrades by mutableStateOf<List<LumberModelClass>>(emptyList())

    val upgrades: List<LumberModelClass> get() = lumber_upgrades
    val unlockedUpgrades: List<LumberModelClass> get() = lumber_upgrades.filter { it.isUnlocked}

    //keeps track of lumber count
    var totalLumber by mutableStateOf(0)
    private set

    //holds working pet, or null if no pet is working (-1)
    var workingPet by mutableStateOf<PetModel?>(null)
    private set

    //track the timer so it turns off when leaving the screen
    private var timerJob: Job? = null

    //helper property that gets selected upgrade from the list
    val selectedUpgrade: LumberModelClass?
        get() = upgrades.find { it.isSelectedAxe }

    init {
        //loads in lumber count from the database
        totalLumber = database.getLumberCount()

        //checks and unlock axes base on the lumber criteria
        database.checkAndUnlockAxeUpgrades()

        //load upgrades from the database when ViewModel starts
        lumber_upgrades = database.getAllLumberUpgrades()
        //loads in the current working pet from the database
        workingPet = database.getOwnedPets().find { it.isWorking}

        //timer starts when lumber view is opened
        //startLumberTimer()
    }

     fun startLumberTimer() {
        if (timerJob?.isActive == true) return
         timerJob = viewModelScope.launch{
            while (true) {
                delay(3000L) //gets lumber every 3 seconds
                if (workingPet != null) {
                    val woodGained = selectedUpgrade?.effectAmount ?: 1
                    //update compose state
                    totalLumber += woodGained
                    //update new LumberCount to database
                    database.updateLumberCount(totalLumber)

                    database.checkAndUnlockAxeUpgrades()
                    lumber_upgrades = database.getAllLumberUpgrades()
                }
            }
        }
    }

    fun stopLumberTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    //called when the user selects an upgrade in the UI
    fun selectUpgrade(selectedUpgrade: LumberModelClass) {
        //update the database (`is_selected = 1`)
        database.updateSelection(selectedUpgrade.upgradeId, true)

        //refresh the list from the database so the UI updates immediately
        lumber_upgrades = database.getAllLumberUpgrades()
    }

    //clears the working pet
    fun stopWorking(){
        database.stopWorkingPet()
        refreshData()
    }

    //reloads everything from the database (used to refresh the values after data
    //is cleared from options)
    fun refreshData() {
        totalLumber = database.getLumberCount()
        database.checkAndUnlockAxeUpgrades()
        lumber_upgrades = database.getAllLumberUpgrades()
        workingPet = database.getOwnedPets().find { it.isWorking }
    }
}



