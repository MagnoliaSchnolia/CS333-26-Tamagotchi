package com.zybooks.petscreenbrf_forgit

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun ShopLayout(shopViewModel: ShopViewModelClass, navController: NavController, name: String, modifier: Modifier = Modifier) {

    val shopContents = shopViewModel.purchases

    //This code makes the top bar that allows for navigation.
    Box(modifier = modifier.fillMaxSize()) {
        Button(
            onClick = { navController.navigate("pet-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopStart)
        ) {
            Text(text = "<")
        }

        Button(
            onClick = { navController.navigate("options-screen") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopCenter)
        ) {
            Text(text = "Options")
        }

        val temp = -1
        Button(

            onClick = { navController.navigate("lumber-screen/$temp") },
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopEnd)
        ) {
            Text(text = ">")
        }
    }

    //This chunk of code creates the drawable asset for the shopkeeper.
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                "=-= THE SHOP =-=",

                modifier = Modifier.offset(y = 80.dp),
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold
            )
            Image(
                modifier = Modifier.offset(y = 100.dp),
                painter = painterResource(R.drawable.shopkeep),
                contentDescription = stringResource(R.string.shopkeeper)
            )
            Spacer(modifier = Modifier.height(100.dp))
            //This chunk of code creates the list of available repurchases.

            LazyColumn(
                modifier = Modifier
                    .width(600.dp)
                    .heightIn(max = 300.dp)
            ) {
                items(shopContents) { shopItem ->
                    ShopCard(
                        shopItem = shopItem,
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun ShopCard(shopItem: ShopModelClass, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val logs = 0


    // Safe fallback checks if getIdentifier() returned 0
    val titleText = if (shopItem.title != 0) stringResource(shopItem.title) else shopItem.hoverText
    val descText = if (shopItem.description != 0) stringResource(shopItem.description) else "Item Description"
    val imageRes = if (shopItem.imageResourceId != 0) shopItem.imageResourceId else R.drawable.food
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = {
                    // Pass shopItem.title (valid string resource ID) instead of contentId (DB primary key)
                    // to prevent Resources$NotFoundException (#0x0 or invalid string ID) in ShopPopUp.
                    val intent = ShopPopUp.shopGetIntent(
                        context, shopItem.title, imageRes, shopItem.hoverText
                    )
                    context.startActivity(intent)
                }
            ) {
                Image(
                    painter = painterResource(imageRes),
                    contentDescription = titleText,
                    modifier = Modifier
                        .size(64.dp)
                        .padding(2.dp)
                )
            }
            Column {
                Text( // Item Name
                    text = titleText,
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(start = 6.dp)
                )
                Text( // Item Description
                    text = descText,
                    style = MaterialTheme.typography.displayMedium,
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(start = 6.dp)
                )
                Text("Cost: $logs")
            }
        }
    }
}