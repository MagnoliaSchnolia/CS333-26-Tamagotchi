package com.zybooks.petscreenbrf_forgit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ShopViewModelClass(private val database: Database): ViewModel() {

    private var _upgrades by mutableStateOf<List<ShopModelClass>>(emptyList())

    val upgrades: List<ShopModelClass> get() = _upgrades

    init {
        _upgrades = database.getAllShopUpgrades()

    }
}
