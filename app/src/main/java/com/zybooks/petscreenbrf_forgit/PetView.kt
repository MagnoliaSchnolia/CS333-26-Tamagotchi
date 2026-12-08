package com.zybooks.petscreenbrf_forgit


import android.app.Activity
import android.content.Intent
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.Animatable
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController

//This would be the view
//The pet data class would be the model
//Customizing and adding logic to the data class like in GalleryViewModel would be the ViewModel

@Composable
fun PetScreenVisuals(
    petViewModel: PetViewModel,
    navController: NavController,
    modifier: Modifier = Modifier) {

    var imageBitmap = ImageBitmap.imageResource(R.drawable.placeholder_pet)
    //Viewmodel of pets
    //val petViewModel: PetViewModel = viewModel()

    for (pet in petViewModel.ownedPetList) {
        if (pet.isSelected == true) {
            imageBitmap = ImageBitmap.imageResource(pet.petImage)
            var selectedPet = pet
        }
    }

    Box(modifier = modifier.fillMaxSize()){//.padding(16.dp)) {

        //Button for getting to lumberScreen
        val workingPet = petViewModel.getWorkPet()
        Button(onClick = { navController.navigate("lumber-screen/$workingPet")},
        modifier = Modifier.padding(16.dp).align(Alignment.TopStart)){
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
        )

        //Button to get to shop screen
        Button(onClick = { navController.navigate("shop-screen") },
            modifier = Modifier.padding(16.dp).align(Alignment.TopEnd)){
            Text(text = ">")
        }

        //Food bowl
        Image(
            painter = painterResource(R.drawable.food_bowl),
            contentDescription = "Food Bowl",
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .offset(0.dp, 250.dp)
                .size(100.dp)
        )

        //Logic for the pet moving around the screen and changing its behaviours
        PetLogic(petViewModel.selectedPet, imageBitmap)

        //Basic stat display
        Text(
            text = "Affection: ${petViewModel.selectedPet.petLove}" +
                    "\nEnergy: ${petViewModel.selectedPet.petEnergy}" +
                    "\nHunger: ${petViewModel.selectedPet.petHunger}" +
                    "\nThirst: ${petViewModel.selectedPet.petThirst}",
            modifier = Modifier.align(Alignment.BottomCenter).offset(0.dp, -50.dp)
        )

        //Dropdown menu for selecting and assigning pets to work
        PetCardDropdownMenu(petViewModel, Modifier.align(Alignment.TopCenter))

    }
}

//Pet card for use in the dropdown menu
@Composable
fun PetCard(petViewModel: PetViewModel, petModel: PetModel, imageBitmap: ImageBitmap) {
    //context used for opening other activities
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        Column(modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            /*val launcher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.StartActivityForResult()
            ) { result ->
                if (result.resultCode == Activity.RESULT_OK) {
                    val updatedPet = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        result.data?.getSerializableExtra(MinePlaceholder.EXTRA_PET, PetModel::class.java)
                    } else {
                        @Suppress("DEPRECATION")
                        result.data?.getSerializableExtra(MinePlaceholder.EXTRA_PET) as? PetModel
                    }

                    if (updatedPet != null) {
                        // Update stats in ViewModel
                        petViewModel.updatePetStats(updatedPet)
                    }
                }
            }*/
            Text(text = stringResource(petModel.name))
            Row(modifier = Modifier.fillMaxWidth()){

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
                }) {Text(text =  "<" )}

                Button(onClick = {petViewModel.selectPet(petModel)}) {Text(text =  "v" )}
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
                PetCard(PetViewModel, pet, ImageBitmap.imageResource(pet.petImage))
            }
        }
    }



}

//Composable used for dictating what animation/what should the pet be doing
//See PetModel.kt for breakdown of petState
@Composable
fun PetLogic(petModel: PetModel, imageBitmap: ImageBitmap){
    when (petModel.petState){
        PetStates.IDLE, PetStates.BADIDLE -> PetIdle(petModel, imageBitmap)
        PetStates.MOVING, PetStates.SPOOKED, PetStates.SPOOKEDMOVING -> PetMove(petModel, imageBitmap)
        else -> {}
    }
}

// Timer using LaunchedEffect to swap between frames of the animation being displayed
//This could definitely be made to be better but it works for the scope of this project
//Where every animation is two frames max lol
@Composable
fun FrameTimer(): Int{
    var currentFrame by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (true) {
            delay(1000L) // Wait 1 second (1000 milliseconds)
            if (currentFrame == 0){
                currentFrame = 1
            } else {
                currentFrame = 0
            }
        }
    }
    return currentFrame
}

@Composable
fun StateTimer() {
    LaunchedEffect(Unit) {
        while (true) {
            delay(5000L) // Wait 5 seconds (5000 milliseconds)
        }
    }
}

//Composable used to make the pet walk around the screen.
//Pet will go towards food and water bowls if stats are low
@Composable
fun PetMove(petModel: PetModel, imageBitmap: ImageBitmap, ) {
    val currentFrame = FrameTimer()

    val screenWidth = LocalWindowInfo.current.containerSize.width.toFloat()
    val screenHeight = LocalWindowInfo.current.containerSize.height.toFloat()

    // Initialize position (Center of screen)
    val petPosition = remember {
        Animatable(
            initialValue = Offset(screenWidth / 2f, screenHeight / 2f),
            typeConverter = Offset.VectorConverter
        )
    }

    // Continuous loop: Each iteration starts where the previous one ended
    LaunchedEffect(Unit) {
        while (isActive) {
            // Pick next random target destination
            val nextTargetX = Random.nextFloat() * (screenWidth - 400f).coerceAtLeast(1f)
            val nextTargetY = Random.nextFloat() * (screenHeight - 400f).coerceAtLeast(1f)
            val nextTarget = Offset(nextTargetX, nextTargetY)

            // Animates from petPosition.value (end of last move) to nextTarget
            petPosition.animateTo(
                targetValue = nextTarget,
                animationSpec = tween(durationMillis = 3000, easing = LinearEasing)
            )
        }
    }

    //Image display, changes when animating
    Canvas(modifier = Modifier
        .size(130.dp)
        .graphicsLayer{
            translationX = petPosition.value.x
            translationY = petPosition.value.y}

    ) {
        drawImage(
            image = imageBitmap,
            // Where to start cropping on the original image (in pixels)
            srcOffset =
                //Swaps between idle1 and idle2 if state is 0
                if (currentFrame == 0){
                    IntOffset(400, 0)
                } else {IntOffset(600, 0)},
            // How much of the original image to take (in pixels)
            srcSize = IntSize(200, 200),
            // Scale the cropped piece to fill the Canvas
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }

}

@Composable
fun PetIdle(
    petModel: PetModel,
    imageBitmap: ImageBitmap
) {
    val currentFrame = FrameTimer()
    Canvas(modifier = Modifier.size(130.dp)) {
        drawImage(
            image = imageBitmap,
            // Where to start cropping on the original image (in pixels)
            srcOffset =
                if (petModel.petState == PetStates.IDLE){
                    //Swaps between idle1 and idle2 if state is 0
                    if (currentFrame == 0){
                        IntOffset(0, 0)
                    } else {IntOffset(200, 0)}}
                else {
                    //swaps between badidle1 and badidle2 if state isn't 0
                    if (currentFrame == 0){
                        IntOffset(400, 200)
                    } else {IntOffset(600, 200)}
                },
            // How much of the original image to take (in pixels)
            srcSize = IntSize(200, 200),
            // Scale the cropped piece to fill the Canvas
            dstSize = IntSize(size.width.toInt(), size.height.toInt())
        )
    }
}
