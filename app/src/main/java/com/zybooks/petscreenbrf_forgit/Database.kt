package com.zybooks.petscreenbrf_forgit

fun LoadPetItems() : List<PetModel> {
    return listOf(
        PetModel(0, "Wormholder", R.drawable.placeholder_pet, true, false, true, PetStates.MOVING),
        PetModel(1, "Purpleholder", R.drawable.purpleplaceholder_pet, false, false, true, PetStates.IDLE)

    )
}