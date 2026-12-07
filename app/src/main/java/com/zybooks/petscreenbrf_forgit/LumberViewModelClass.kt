package com.zybooks.petscreenbrf_forgit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class LumberViewModelClass(private val database: Database): ViewModel() {

    //val lumber_upgrades = database.getAllLumberUpgrades()

    //private val _upgrades = MutableStateFlow<List<LumberModelClass>>(emptyList())
    // private val _upgrades by mutableStateOf(emptyList<LumberModelClass>())
    private var _upgrades by mutableStateOf<List<LumberModelClass>>(emptyList())


    val upgrades: List<LumberModelClass> get() = _upgrades

    init {
        _upgrades = database.getAllLumberUpgrades()

    }
}
/*
    //Initialize state using the database
    //private val _lumberModelClass = MutableStateFlow(Database.woodCuttingUpgrades())

    //Expose state to the UI with stateFlow
    //val lumberModelClass: StateFlow<List<LumberModelClass>> = _lumberModelClass.asStateFlow()

    //Event function to modify the state
    fun addWoodCuttingUpgrade(stringResourceId: Int, imageResourceId: Int, upgradeText: String, lumberTypeOfUpgrade: String) {
        val newWoodCuttingUpgrade = LumberModelClass(
            stringResourceId = stringResourceId,
            imageResourceId = imageResourceId,
            upgradeText = upgradeText,
        )
        _lumberModelClass.value = _lumberModelClass.value + newWoodCuttingUpgrade

    }
    fun removeWoodCuttingUpgrade(lumberModelClass: LumberModelClass) {
        _lumberModelClass.value = _lumberModelClass.value - lumberModelClass
    }
}


 */

