package com.zybooks.petscreenbrf_forgit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ShopViewModelClass(private val database: Database): ViewModel() {

    private var _purchases by mutableStateOf<List<ShopModelClass>>(emptyList())

    val purchases: List<ShopModelClass> get() = _purchases

    init {
        _purchases = database.getAllShopUpgrades()
    }
}