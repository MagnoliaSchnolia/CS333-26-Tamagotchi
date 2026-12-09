package com.zybooks.petscreenbrf_forgit

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class ShopModelClass (
    val contentId: Int,
    @StringRes val title: Int,
    @StringRes val description: Int,
    @DrawableRes val imageResourceId: Int,
    val hoverText: String,
    val cost: Int,
    val isSelected: Boolean
)
