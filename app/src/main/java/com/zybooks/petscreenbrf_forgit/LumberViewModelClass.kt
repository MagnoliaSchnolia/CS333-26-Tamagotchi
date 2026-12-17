package com.zybooks.petscreenbrf_forgit

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
class LumberViewModelClass(application: Application) : AndroidViewModel(application) {

    //instantiate your SQLite database helper
    private val database = Database(application)

    //compose state holding your upgrades list
    private var lumber_upgrades by mutableStateOf<List<LumberModelClass>>(emptyList())
    val upgrades: List<LumberModelClass> get() = lumber_upgrades

    //helper property that gets selected upgrade from the list
    val selectedUpgrade: LumberModelClass?
        get() = upgrades.find { it.isSelectedAxe }

    init {
        //load upgrades from the database when ViewModel starts
        lumber_upgrades = database.getAllLumberUpgrades()
    }

    //called when the user selects an upgrade in the UI
    fun selectUpgrade(selectedUpgrade: LumberModelClass) {
        //update the database (`is_selected = 1`)
        database.updateSelection(selectedUpgrade.upgradeId, true)

        //refresh the list from the database so the UI updates immediately
        lumber_upgrades = database.getAllLumberUpgrades()
    }
}
/*
class LumberViewModelClass(private val database: Database): ViewModel() {
//class LumberViewModelClass(application: Application) : AndroidViewModel(application) {

    private var lumber_upgrades by mutableStateOf<List<LumberModelClass>>(emptyList())


    val upgrades: List<LumberModelClass> get() = lumber_upgrades

    init {
        lumber_upgrades =database.getAllLumberUpgrades()

    }
}

 */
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


