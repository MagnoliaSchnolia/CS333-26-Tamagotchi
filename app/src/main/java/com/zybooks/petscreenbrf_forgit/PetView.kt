package com.zybooks.petscreenbrf_forgit


import android.app.Activity
import android.content.Intent
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector2D
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlin.random.Random
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput

//This would be the view
//The pet data class would be the model
//Customizing and adding logic to the data class like in GalleryViewModel would be the ViewModel

@Composable
fun PetScreenVisuals(
    petViewModel: PetViewModel,
    navController: NavController,
    modifier: Modifier = Modifier
) {

    //Remembered (sorry) variables for use in collision detection later. Using Rects to track their bounding boxes
    var petBounds by remember { mutableStateOf(Rect.Zero) }
    var waterBowlBounds by remember { mutableStateOf(Rect.Zero) }
    var foodBowlBounds by remember { mutableStateOf(Rect.Zero) }
    //var eatingCheck by remember { mutableStateOf(false) }

    var imageBitmap = ImageBitmap.imageResource(R.drawable.placeholder_pet)

    //gets the selected pet from ownedpetList, to display and modify their stats
    for (pet in petViewModel.ownedPetList) {
        if (pet.isSelectedPet) {
            val imageRes = if (pet.petImage != 0) pet.petImage else R.drawable.placeholder_pet
            imageBitmap = ImageBitmap.imageResource(imageRes)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {//.padding(16.dp)) {

        //Logic for the pet moving around the screen and changing its behaviours
        //Has to be up here in order for the buttons to go above the pet,
        //as this is what actually renders them
        PetLogic(
            petViewModel.selectedPet,
            imageBitmap,
            foodBowlBounds,
            waterBowlBounds,
            onPetPressed = {
                // 1. When finger touches down: Set to PETTED and boost affection
                petViewModel.updatePetStats(petViewModel.selectedPet.typeOfPet) { pet ->
                    pet.copy(
                        petState = PetStates.PETTED
                    )
                }
            },
            onPetReleased = {
                // 2. When finger is lifted: Reset back to IDLE
                petViewModel.updatePetStats(petViewModel.selectedPet.typeOfPet) { pet ->
                    if (pet.petState == PetStates.PETTED) {
                        pet.copy(petState = PetStates.IDLE)
                    } else pet
                }
            },
            onPetPositioned = { newBounds -> petBounds = newBounds })

        //Button for getting to lumberScreen
        val workingPet = petViewModel.getWorkPet()
        Button(
            onClick = { navController.navigate("lumber-screen/$workingPet") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Text(text = "<")
        }

        //Water bowl
        Image(
            painter = painterResource(R.drawable.water_bowl),
            contentDescription = "Water Bowl",
            modifier = Modifier
                .align(Alignment.CenterStart)
                .offset(0.dp, -250.dp)
                .size(100.dp)
                .onGloballyPositioned { coordinates ->
                    waterBowlBounds = coordinates.boundsInRoot()
                }
        )

        //Button to get to shop screen
        Button(
            onClick = { navController.navigate("shop-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopEnd)
        ) {
            Text(text = ">")
        }

        //Food bowl, .onGlobally positioned used to track its boundaries and
        // if other bounds are intercepting
        Image(
            painter = painterResource(R.drawable.food_bowl),
            contentDescription = "Food Bowl",
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(0.dp, 250.dp)
                .size(100.dp)
                .onGloballyPositioned { coordinates ->
                    foodBowlBounds = coordinates.boundsInRoot()
                }
        )


        //Logic and timer for changing what state the pet is in
        StateTimer(petViewModel.selectedPet, petViewModel)

        //Basic stat display
        Text(
            text = "Affection: ${petViewModel.selectedPet.petLove}" +
                    "\nEnergy: ${petViewModel.selectedPet.petEnergy}" +
                    "\nHunger: ${petViewModel.selectedPet.petHunger}" +
                    "\nThirst: ${petViewModel.selectedPet.petThirst}",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .offset(0.dp, -50.dp)
        )

        //Dropdown menu for selecting and assigning pets to work
        PetCardDropdownMenu(petViewModel, Modifier.align(Alignment.TopCenter))


    }

    //Logic for collision detection with food and water bowls
    val isTouchingFood = !petBounds.isEmpty && !foodBowlBounds.isEmpty && petBounds.overlaps(foodBowlBounds) && petViewModel.selectedPet.petHunger < 50f
    val isTouchingWater = !petBounds.isEmpty && !waterBowlBounds.isEmpty && petBounds.overlaps(waterBowlBounds) && petViewModel.selectedPet.petThirst < 60f
    LaunchedEffect(isTouchingFood, isTouchingWater) {
        // Only start the timer loop if the pet is touching a bowl
        if (isTouchingFood || isTouchingWater) {
            while (isActive) {

                // increase Hunger while touching food bowl
                if (petBounds.overlaps(foodBowlBounds) && petViewModel.selectedPet.petHunger < 100f) {
                    petViewModel.selectedPet.petState = PetStates.EATING
                    petViewModel.updatePetStats(petViewModel.selectedPet.typeOfPet) { pet ->
                        pet.copy(
                            petHunger = (pet.petHunger + 30f).coerceAtMost(100f),
                            petState = PetStates.EATING
                            )
                    }
                }

                // increase Thirst while touching water bowl
                if (petBounds.overlaps(waterBowlBounds) && petViewModel.selectedPet.petThirst < 100f) {
                    petViewModel.selectedPet.petState = PetStates.EATING
                    petViewModel.updatePetStats(petViewModel.selectedPet.typeOfPet) { pet ->
                        pet.copy(
                            petThirst = (pet.petThirst + 30f).coerceAtMost(100f),
                            petState = PetStates.EATING
                        )
                    }
                }

                delay(500L)  // Tick every 500ms (2 times per second)
            }
        }
    }
}

//Pet card for use in the dropdown menu. Has image, name, button to select pet,
//And a button to launch the lumber screen and send the pet to work
@Composable
fun PetCard(petViewModel: PetViewModel, petModel: PetModel, imageBitmap: ImageBitmap) {
    //context used for opening other activities
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            val petNameRes = if (petModel.name != 0) petModel.name else R.string.wormholder
            Text(text = stringResource(petNameRes))
            Row(modifier = Modifier.fillMaxWidth()) {

                //Image from spritesheet
                Canvas(modifier = Modifier.size(75.dp)) {
                    drawImage(
                        image = imageBitmap,
                        // Where to start cropping on the original image (in pixels)
                        srcOffset = IntOffset(0, 0),
                        // How much of the original image to take (in pixels)
                        srcSize = IntSize(200, 200),
                        // Scale the cropped piece to fill the Canvas
                        dstSize = IntSize(size.width.toInt(), size.height.toInt())
                    )
                }

                Text(text = "${(petModel.petLove + petModel.petEnergy + petModel.petHunger + petModel.petThirst) / 4}%")

                Button(onClick = {
                    petViewModel.setWorkPet(petModel)
                    /*val intent = Intent(context, MinePlaceholder::class.java).apply {
                        putExtra(MinePlaceholder.EXTRA_PET, petModel)
                    }*/

                    // Launch via the launcher instead of context.startActivity
                    //Doing this so that the stats between screens can be updated
                    //launcher.launch(intent)
                }) { Text(text = "<") }

                Button(onClick = { petViewModel.selectPet(petModel) }) { Text(text = "v") }
            }
        }
    }
}

//Drop down menu for selecting pets and sending pets to work
@Composable
fun PetCardDropdownMenu(PetViewModel: PetViewModel, modifier: Modifier = Modifier) {

    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier.padding(16.dp)) {
        // Trigger button
        Button(onClick = { expanded = true }) {
            Text("Select Pets")
        }

        // Dropdown menu containing Cards
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.width(300.dp) // Optional: constrain menu width
        ) {
            PetViewModel.ownedPetList.forEach { pet ->
                val imageRes = if (pet.petImage != 0) pet.petImage else R.drawable.placeholder_pet
                PetCard(PetViewModel, pet, ImageBitmap.imageResource(imageRes))
            }
        }
    }


}

//Composable used for dictating what animation/what should the pet be doing
//See PetModel.kt for breakdown of petState
@Composable
fun PetLogic(
    petModel: PetModel,
    imageBitmap: ImageBitmap,
    foodbowlBounds: Rect,
    waterBowlBounds: Rect,
    onPetPressed: () -> Unit,
    onPetReleased: () -> Unit,
    onPetPositioned: (Rect) -> Unit
) {
    val screenWidth = LocalWindowInfo.current.containerSize.width.toFloat()
    val screenHeight = LocalWindowInfo.current.containerSize.height.toFloat()

    // Initialize position (Center of screen)
    val petPosition = remember {
        Animatable(
            initialValue = Offset(screenWidth / 2f, screenHeight / 2f),
            typeConverter = Offset.VectorConverter
        )
    }

    Box(
        modifier = Modifier
            .size(130.dp)
            .graphicsLayer {
                translationX = petPosition.value.x
                translationY = petPosition.value.y
            }
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        onPetPressed() // Touch down: set PETTED
                        try {
                            awaitRelease() // Holds while finger is down!
                        } finally {
                            onPetReleased() // Finger lifted: reset to IDLE
                        }
                    }
                )
            }
            .onGloballyPositioned { coordinates ->
                onPetPositioned(coordinates.boundsInRoot())
            }
    ) {
        when (petModel.petState) {
            PetStates.IDLE, PetStates.BADIDLE -> PetIdle(petModel, imageBitmap)
            PetStates.MOVING, PetStates.SPOOKED, PetStates.SPOOKEDMOVING -> PetMove(
                petModel,
                imageBitmap,
                petPosition,
                foodbowlBounds,
                waterBowlBounds
            )
            PetStates.SLEEPING -> PetSleep(petModel, imageBitmap)
            PetStates.EATING -> PetEat(petModel, imageBitmap)
            PetStates.PETTED -> PetLoved(petModel, imageBitmap)
            else -> PetIdle(petModel, imageBitmap)
        }
    }
}

// Timer using LaunchedEffect to swap between frames of the animation being displayed
//This could definitely be made to be better but it works for the scope of this project
//Where every animation is two frames max lol
@Composable
fun FrameTimer(): Int {
    var currentFrame by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L) // Wait 1 second (1000 milliseconds)
            if (currentFrame == 0) {
                currentFrame = 1
            } else {
                currentFrame = 0
            }
        }
    }
    return currentFrame
}

//Timer for use in changing the pet's state and passively lowering their stats over time
@Composable
fun StateTimer(petModel: PetModel, petViewModel: PetViewModel) {
    LaunchedEffect(petModel) {
        while (true) {
            delay(3000L) // Wait 5 seconds (5000 milliseconds)
            //Have to copy the stats in order to update the stat displays when selectedPet is changed
            petViewModel.updatePetStats(petModel.typeOfPet) { pet ->
                val newLove = if (pet.petState == PetStates.PETTED) {
                    (pet.petLove + 40f).coerceAtMost(100f)
                } else {
                    (pet.petLove - 1f).coerceAtLeast(0f)
                }

                // Logic for energy
                val newEnergy = if (pet.petState == PetStates.SLEEPING) {
                    (pet.petEnergy + 40f).coerceAtMost(100f) // Increase energy when sleeping
                } else {
                    (pet.petEnergy - 1f).coerceAtLeast(0f)   // Decrease energy when awake
                }

                val newHunger = (pet.petHunger - 1f).coerceAtLeast(0f)
                val newThirst = (pet.petThirst - 1f).coerceAtLeast(0f)

                //LOGIC FOR SWITCHING STATES
                val newPetState = if (pet.petState != PetStates.PETTED) {
                    when {
                        // If sleeping and energy is fully restored (100f), wake up to IDLE
                        pet.petState == PetStates.SLEEPING -> {
                            if (newEnergy >= 100f) PetStates.IDLE else PetStates.SLEEPING
                        }

                        // If energy is depleted (< 25f), go to sleep
                        newEnergy < 25f -> PetStates.SLEEPING

                        // If hungry or thirsty, move towards bowls
                        //Logic for moving towards bowls is in the PetMove function, which has
                        //The code for moving the pet at all
                        newHunger < 50f || newThirst < 60f -> PetStates.MOVING

                        // Otherwise, wander randomly between IDLE, BADIDLE, and MOVING
                        else -> {
                            val randStateCheck = (1..3).random()
                            if (randStateCheck < 3) {
                                if (newHunger < 25f || newThirst < 25f || newEnergy < 25f || newLove < 25f) {
                                    PetStates.BADIDLE
                                } else {
                                    PetStates.IDLE
                                }
                            } else {
                                PetStates.MOVING
                            }
                        }
                    }
                } else PetStates.PETTED

                pet.copy(
                    petLove = newLove,
                    petEnergy = newEnergy,
                    petHunger = newHunger,
                    petThirst = newThirst,
                    petState = newPetState
                )
            }
        }
    }
}

//Composable used to make the pet walk around the screen.
//Pet will go towards food and water bowls if stats are low
@Composable
fun PetMove(
    petModel: PetModel,
    imageBitmap: ImageBitmap,
    petPosition: Animatable<Offset, AnimationVector2D>, // 👈 Shared Animatable position
    foodBowlBounds: Rect,
    waterBowlBounds: Rect
) {
    val currentFrame = FrameTimer()
    val screenWidth = LocalWindowInfo.current.containerSize.width.toFloat()
    val screenHeight = LocalWindowInfo.current.containerSize.height.toFloat()

    // Continuous loop: Each iteration starts where the previous one ended
    LaunchedEffect(petModel.petHunger, petModel.petThirst, foodBowlBounds, waterBowlBounds) {
        while (isActive) {
            val nextTarget: Offset = when {
                // If hungry, walk directly to the food bowl
                petModel.petHunger < 50f && !foodBowlBounds.isEmpty -> {
                    Offset(foodBowlBounds.left, foodBowlBounds.top)
                }
                // If thirsty, walk directly to the water bowl
                petModel.petThirst < 60f && !waterBowlBounds.isEmpty -> {
                    Offset(waterBowlBounds.left, waterBowlBounds.top)
                }
                // Otherwise, wander to a random position
                else -> {
                    val nextTargetX = Random.nextFloat() * (screenWidth - 400f).coerceAtLeast(1f)
                    val nextTargetY = Random.nextFloat() * (screenHeight - 400f).coerceAtLeast(1f)
                    Offset(nextTargetX, nextTargetY)
                }
            }

            // Animates from petPosition.value (end of last move) to nextTarget
            petPosition.animateTo(
                targetValue = nextTarget,
                animationSpec = tween(durationMillis = 3000, easing = LinearEasing)
            )
        }
    }

    //Image display, changes when animating
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawImage(
            image = imageBitmap,
            srcOffset = if (currentFrame == 0) IntOffset(400, 0) else IntOffset(600, 0),
            srcSize = IntSize(200, 200),
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}

@Composable
fun PetIdle(petModel: PetModel, imageBitmap: ImageBitmap) {
    val currentFrame = FrameTimer()
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawImage(
            image = imageBitmap,
            srcOffset = if (petModel.petState == PetStates.IDLE) {
                if (currentFrame == 0) IntOffset(0, 0) else IntOffset(200, 0)
            } else {
                if (currentFrame == 0) IntOffset(400, 200) else IntOffset(600, 200)
            },
            srcSize = IntSize(200, 200),
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}

@Composable
fun PetSleep(petModel: PetModel, imageBitmap: ImageBitmap) {
    val currentFrame = FrameTimer()
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawImage(
            image = imageBitmap,
            srcOffset = if (currentFrame == 0) IntOffset(0, 200) else IntOffset(200, 200),
            srcSize = IntSize(200, 200),
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}

@Composable
fun PetEat(petModel: PetModel, imageBitmap: ImageBitmap) {
    val currentFrame = FrameTimer()
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawImage(
            image = imageBitmap,
            srcOffset = if (currentFrame == 0) IntOffset(1000, 0) else IntOffset(1200, 0),
            srcSize = IntSize(200, 200),
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}

@Composable
fun PetLoved(petModel: PetModel, imageBitmap: ImageBitmap) {
    val currentFrame = FrameTimer()
    Canvas(modifier = Modifier.fillMaxSize()) {
        drawImage(
            image = imageBitmap,
            srcOffset = if (currentFrame == 0) IntOffset(1400, 0) else IntOffset(1600, 0),
            srcSize = IntSize(200, 200),
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}
