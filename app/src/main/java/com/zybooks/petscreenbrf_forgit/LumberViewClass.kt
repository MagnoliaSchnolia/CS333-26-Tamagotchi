package com.zybooks.petscreenbrf_forgit

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize


@Composable
fun FarmingAppScreen(
    lumberViewModel: LumberViewModelClass,
    navController: NavController,
    workingPetID: Int?
) {
    //Collect the state from your ViewModel so the UI reacts to change automatically
    //Takes from ViewModel that takes information from the DataBase to access continue additions

    //starts the timer refreshes LumberViewModel state whenever the screen is opened
    // (helps reset things to 0 if cleared from options) and stops the timer when navigating
    DisposableEffect(Unit) {
        lumberViewModel.refreshData()
        lumberViewModel.startLumberTimer()
        onDispose {
            lumberViewModel.stopLumberTimer()
        }
    }


    Box(modifier = Modifier.fillMaxSize()) {

        //title
        FarmingScreenTop(
            farmingscreentop = lumberViewModel.unlockedUpgrades,
            lumberViewModel = lumberViewModel, //changed, passes the viewmodel to show is_selected
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
        )
        //Button to get to shop screen
        Button(
            onClick = { navController.navigate("shop-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Text(text = "<")
        }

        //Button to get to pet screen
        Button(
            onClick = { navController.navigate("pet-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopEnd)

        ) {
            Text(text = ">")
        }

        //farming animation
        FarmingScreenCenter(
            lumberViewModel = lumberViewModel,
            modifier = Modifier.align(Alignment.Center)
        )

        //upgrades and description
        FarmingScreenBottom(
            farmingscreenbottom = lumberViewModel.unlockedUpgrades,
            lumberViewModel = lumberViewModel, //changed, passes the viewmodel to show is_selected
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)


        )
    }
}

@Composable
fun FarmingScreenTop(
    farmingscreentop: List<LumberModelClass>,
    lumberViewModel: LumberViewModelClass,
    modifier: Modifier = Modifier
) {

    val currentUpgrade = lumberViewModel.selectedUpgrade

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .width(500.dp)
    ) {

        Surface(
            modifier = Modifier
                .width(1000.dp)
                .padding(20.dp),
            shadowElevation = 10.dp,
            color = Color.White
        )
        {


            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = stringResource(R.string.idle_screen_name),
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center
                )
                /*
                if (currentUpgrade != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Selected: ${stringResource(currentUpgrade.stringResourceId)} " +
                                "(${currentUpgrade.upgradeText})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )
                }

                 */

            }


        }
    }
}


@Composable
fun FarmingScreenCenter(
    lumberViewModel: LumberViewModelClass,
    modifier: Modifier = Modifier
) {
    val workingPet = lumberViewModel.workingPet
    val selectedAxe = lumberViewModel.selectedUpgrade

    //chop animation when lumber is added
    val axeAngle = remember { Animatable(0f) }
    LaunchedEffect(lumberViewModel.totalLumber) {
        if (workingPet != null && lumberViewModel.totalLumber > 0) {
            //chop animation that goes down at -60 degrees, and goes up to 0 degrees
            axeAngle.animateTo(-60f, animationSpec = tween(150))
            axeAngle.animateTo(0f, animationSpec = tween(250))
        }
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier.padding(16.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            //pet working animiation
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(140.dp)
            ) {
                if (workingPet != null && workingPet.petImage != 0) {
                    val petBitmap = ImageBitmap.imageResource(workingPet.petImage)
                    Canvas(modifier = Modifier.size(80.dp)) {
                        drawImage(
                            image = petBitmap,
                            srcOffset = IntOffset(0, 0),
                            srcSize = IntSize(200, 200),
                            dstSize = IntSize(size.width.toInt(), size.height.toInt())
                        )
                    }
                } else {
                    Text(text = "No pet working", color = Color.Gray)
                }

                //axe overlay layer on top of the pet to allow rotation swings to just the axe
                if (workingPet != null && selectedAxe != null && selectedAxe.imageResourceId != 0) {
                    Image(
                        painter = painterResource(selectedAxe.imageResourceId),
                        contentDescription = "Selected Axe",
                        modifier = Modifier
                            .size(55.dp)
                            .offset(x = 40.dp, y = (-15).dp)
                            .graphicsLayer {
                                rotationZ = axeAngle.value // Applies chop animation!
                            }
                    )

            }
        }

    }
    Spacer(modifier = Modifier.width(20.dp))

    // 2. TREE IMAGE (Or tree drawable if you have tree.png in res/drawable)
    // If you add tree.png to res/drawable, use: painterResource(R.drawable.tree)
    Text(
        text = "🌲",
        fontSize = 90.sp,
        modifier = Modifier.padding(start = 8.dp)
    )
}
}


//Scrollable list for the upgrades
@Composable
fun FarmingCard(
    farming: LumberModelClass,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    //highlight the card when selected vs when it's not selected
    val cardColor = if (farming.isSelectedAxe) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surface
    }


    Card(
        onClick = onSelect, //triggers selection when the card is selected
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    val intent = LumberIconPopUp.lumberGetIntent(
                        context,
                        farming.stringResourceId,
                        farming.imageResourceId,
                        farming.upgradeText
                    )
                    context.startActivity(intent)
                }) {
                Image(
                    painter = painterResource(farming.imageResourceId),
                    contentDescription = stringResource(farming.stringResourceId),
                    modifier = Modifier
                        .size(32.dp)
                        .padding(2.dp)
                )
                // Text(stringResource(R.string.app_name))
            }


            Text(
                text = stringResource(farming.stringResourceId),
                style = MaterialTheme.typography.displayMedium,
                fontSize = 8.sp,
                modifier = Modifier
                    .padding(start = 6.dp)

            )
        }

    }


}

//Both the Scrollable List and the right side icons for the bottom
@Composable
fun FarmingScreenBottom(
    farmingscreenbottom: List<LumberModelClass>, lumberViewModel: LumberViewModelClass,
    modifier: Modifier = Modifier
) {


    //Left side of the column: upgrade list
    Row(
        verticalAlignment = Alignment.Top,
        modifier = modifier
            .width(500.dp)
    ) {
        Column(
            modifier = Modifier.width(200.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.Limber_upgrades),
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 4.dp),
            )

            LazyColumn(
                modifier = Modifier
                    .width(200.dp)
                    .heightIn(max = 300.dp)
                    .background(Color.White, shape = RoundedCornerShape(12.dp))
                    .border(2.dp, Color.Gray, shape = RoundedCornerShape(12.dp))
                    .padding(4.dp)

            ) {

                items(farmingscreenbottom) { farming ->
                    FarmingCard(
                        farming = farming,
                        onSelect = { lumberViewModel.selectUpgrade(farming) }, //onSelect lamnda
                        modifier = Modifier
                    )
                }
            }


        }

        Spacer(modifier = Modifier.width(16.dp))

        //right side of the column: lumber count and working pet
        Column(
            modifier = Modifier
                .weight(1f)
                .background(MaterialTheme.colorScheme.background)
                .padding(top = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            //total lumber owned display
            Text(
                text = "Lumber: ${lumberViewModel.totalLumber}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            if (lumberViewModel.workingPet != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = { lumberViewModel.stopWorking() },
                    modifier = Modifier.height(32.dp)
                ){
                    Text(text = "Stop working", fontSize = 11.sp)
                }
            }

        }
    }
}
