package com.zybooks.petscreenbrf_forgit

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun FarmingAppScreen(lumberViewModel: LumberViewModelClass, navController: NavController, workingPetID: Int?) {
    //Collect the state from your ViewModel so the UI reacts to change automatically
    //Takes from ViewModel that takes information from the DataBase to access continue additions



    Box(modifier = Modifier.fillMaxSize()) {


        FarmingScreenTop(
            farmingscreentop = lumberViewModel.upgrades,
            lumberViewModel = lumberViewModel, //changed, passes the viewmodel to show is_selected
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
        )
        //Button to get to shop screen
        Button( onClick = { navController.navigate("shop-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Text(text = "<")
        }

        //Button to get to pet screen
        Button( onClick = { navController.navigate("pet-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopEnd)

        ) {
            Text(text = ">")
        }

        FarmingScreenBottom(
            farmingscreenbottom = lumberViewModel.upgrades,
            lumberViewModel = lumberViewModel, //changed, passes the viewmodel to show is_selected
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)


        )
    }
}

@Composable
fun FarmingScreenTop(farmingscreentop: List<LumberModelClass>, lumberViewModel: LumberViewModelClass
                     , modifier: Modifier = Modifier) {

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
                        text = stringResource(R.string.app_name),
                        style = MaterialTheme.typography.headlineLarge,
                        textAlign = TextAlign.Center
                    )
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

                }


            }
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

        //Left side of the column

        Row(
            verticalAlignment = Alignment.CenterVertically,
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
            //Right Side of the Column
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.background)
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(farmingscreenbottom[0].imageResourceId),
                        null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 8.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(farmingscreenbottom[0].imageResourceId),
                        null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 8.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(farmingscreenbottom[0].imageResourceId),
                        null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 8.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.background)
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(farmingscreenbottom[0].imageResourceId),
                        null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 8.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(farmingscreenbottom[0].imageResourceId),
                        null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 8.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .padding(4.dp)
                        .background(
                            MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(farmingscreenbottom[0].imageResourceId),
                        null,
                        modifier = Modifier
                            .size(60.dp)
                            .padding(start = 8.dp)
                    )
                }
            }
        }
    }
