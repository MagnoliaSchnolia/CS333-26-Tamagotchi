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
                    painter = painterResource(lumberIcon),
                    contentDescription = null,
                    modifier = Modifier.size(90.dp)
                )

                Text(
                    text = stringResource(description),
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 10.sp
                )
                Text(
                    text = lumberTypeOfUpgrade,
                    style = MaterialTheme.typography.bodyMedium,

                    )
            }
        }
    }


}