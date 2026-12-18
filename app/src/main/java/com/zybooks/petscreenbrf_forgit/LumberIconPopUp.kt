package com.zybooks.petscreenbrf_forgit

import android.content.Context
import androidx.activity.ComponentActivity
import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class LumberIconPopUp : ComponentActivity() {

    companion object {
        private const val LUMBER_ICON = "LUMBER_ICON"
        private const val LUMBER_DESCRIPTION = "LUMBER_DESCRIPTION"
        private const val LUMBER_TYPE_OF_UPGRADE = "LUMBER_TYPE_OF_UPGRADE"


        fun lumberGetIntent(title: Context, stringResourceId: Int, imageResourceId: Int, upgradeText: String): Intent {
            return Intent(title, LumberIconPopUp::class.java).apply {
                putExtra(LUMBER_DESCRIPTION, stringResourceId)
                putExtra(LUMBER_ICON, imageResourceId)
                putExtra(LUMBER_TYPE_OF_UPGRADE, upgradeText)
            }

        }

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lumberIcon = intent.getIntExtra(LUMBER_ICON, 0)
        val lumberDescription = intent.getIntExtra(LUMBER_DESCRIPTION,0)
        val lumberTypeOfUpgrade = intent.getStringExtra(LUMBER_TYPE_OF_UPGRADE) ?: ""


        setContent {
            LumberIconScreen(lumberIcon,lumberDescription, lumberTypeOfUpgrade)

        }
    }
}
@Composable
fun LumberIconScreen(lumberIcon: Int, description: Int, lumberTypeOfUpgrade: String) {
    val context = LocalContext.current
    val activity = context as? ComponentActivity

    //safeguard against uninitialized resource ID #0x0 (Resources$NotFoundException)
    val iconRes = if (lumberIcon != 0) lumberIcon else R.drawable.food
    val descRes = if (description != 0) description else R.string.idle_screen_name

    //outer box to position the axe icon at the Bottom End
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { activity?.finish() } //close the popup when tapping anywhere else
            .padding(bottom = 12.dp, end = 16.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        //semi-transparent black background that hugs the card
        Box(
            modifier = Modifier
                .background(
                    Color.Black.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(16.dp)) //Semi-transparent black background
                .padding(4.dp),
        ) {

            Card(
                modifier = Modifier
                    .width(160.dp)
                    .height(150.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(60.dp)
                    )

                    Text(
                        text = stringResource(descRes),
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 9.sp,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = lumberTypeOfUpgrade,
                        style = MaterialTheme.typography.bodyMedium,

                        )
                }
            }
        }


    }
}

