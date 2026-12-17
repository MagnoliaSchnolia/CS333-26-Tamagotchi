package com.zybooks.petscreenbrf_forgit

import android.content.Context
import androidx.activity.ComponentActivity
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ShopPopUp : ComponentActivity() {

    companion object {
        private const val SHOP_ICON = "SHOP_ICON"
        private const val SHOP_DESCRIPTION = "SHOP_DESCRIPTION"
        private const val SHOP_TYPE_OF_PURCHASE = "SHOP_TYPE_OF_PURCHASE"


        fun shopGetIntent(title: Context, stringResourceId: Int, imageResourceId: Int, upgradeText: String): Intent {
            return Intent(title, LumberIconPopUp::class.java).apply {
                putExtra(SHOP_ICON, stringResourceId)
                putExtra(SHOP_DESCRIPTION, imageResourceId)
                putExtra(SHOP_TYPE_OF_PURCHASE, upgradeText)
            }

        }

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val shopIcon = intent.getIntExtra(SHOP_ICON, 0)
        val shopItemDescription = intent.getIntExtra(SHOP_DESCRIPTION,0)
        val shopTypeOfPurchase = intent.getStringExtra(SHOP_TYPE_OF_PURCHASE) ?: ""


        setContent {
            ShopIconScreen(shopIcon,shopItemDescription, shopTypeOfPurchase)

        }
    }
}
@Composable
fun ShopIconScreen(shopIcon: Int, shopItemDescription: Int, shopTypeOfPurchase: String) {
    Box(
        modifier = Modifier
            .background(Color.Black.copy(alpha = 0.4f)), //Semi-transparent black background
        contentAlignment = Alignment.Center
    ){

        Card(
            modifier = Modifier
                .width(200.dp)
                .height(200.dp)
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Image(
                    painter = painterResource(shopIcon),
                    contentDescription = null,
                    modifier = Modifier.size(90.dp)
                )

                Text(
                    text = stringResource(shopItemDescription),
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 10.sp
                )
                Text(
                    text = shopTypeOfPurchase,
                    style = MaterialTheme.typography.bodyMedium,

                    )
            }
        }
    }


}