package com.zybooks.petscreenbrf_forgit

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/*data class LumberModelClass (

    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int,
    val upgradeText: String


)
*/

data class LumberModelClass(
    val upgradeId: Int,
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int,
    val upgradeText: String,
    val effectAmount: Int,
    val cost: Int,
    val isSelectedAxe: Boolean,
    val isUnlocked: Boolean
)