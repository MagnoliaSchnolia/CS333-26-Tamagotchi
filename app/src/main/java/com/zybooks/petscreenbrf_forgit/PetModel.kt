package com.zybooks.petscreenbrf_forgit



import java.io.Serializable

//Made Serializable in order to pass it into intents
data class PetModel(
    //make enum vvvv
    val typeOfPet: Int,
    val name: Int,//String,
    val petImage: Int,
    var isSelectedPet: Boolean,
    var isWorking: Boolean,
    var isOwned: Boolean = false,
    //Make enum vvvv
    var petState: PetStates = PetStates.IDLE,
    //0 = idle, happens whenever it is not moving
    //1 = moving, happens on its own, overrides idle
    //2 = spooked, happens when tapped
    //3 = spooked + moving, moves faster for a short time
    //4 = eating, happens when it is in contact with food or water bowls. Refills food/water
    //5 = sleep, happens when tired. Disturbed if tapped. Refills energy
    //6 = petted, happens when tapped and held, refills love.
    //7 = bad Idle, happens when pets stats are low. overrides idle
    var petLove: Float = 100f,
    var petEnergy: Float = 100f,
    var petHunger: Float = 100f,
    var petThirst: Float = 100f,
)// : Serializable

enum class PetStates (val state: Int) {
    IDLE(0),
    MOVING(1),
    SPOOKED(2),
    SPOOKEDMOVING(3),
    EATING(4),
    SLEEPING(5),
    PETTED(6),
    BADIDLE(7);

    //Used for converting an integer to an enum
    companion object {
        // Returns the matching enum, or defaults to IDLE if the integer isn't found
        fun fromId(id: Int): PetStates {
            return entries.find { it.state == id } ?: IDLE
        }
    }
}

