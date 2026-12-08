package com.zybooks.petscreenbrf_forgit


import android.app.Activity
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.collections.minusAssign
import kotlin.compareTo

class MinePlaceholder : ComponentActivity() {/*
    companion object {
        const val EXTRA_PET = "com.zybooks.petscreenfinalproject.pet"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Get the petModel, make sure its valid
        //Had to ask how to use serializables for this
        val pet = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(EXTRA_PET, PetModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra(EXTRA_PET) as? PetModel
        }

        setContent {
            if (pet != null) {
                MineScreen(pet)
                MineTimer(pet)
            } else {
                Text(text = "Pet Not Found", fontSize = 24.sp)
            }
        }
    }


    @Composable
    fun MineScreen(pet: PetModel) {
        //This composable will be passed the
        //values that it will display

        val context = LocalContext.current
        var imageBitmap = ImageBitmap.imageResource(pet.petImage)


        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Canvas(modifier = Modifier.size(200.dp)) {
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
            Text(
                text = "${pet.name} is currently working. Stats are being Lowered",
                fontSize = 32.sp
            )

            Button(
                onClick = {
                    // Closes MinePlaceholder Activity and returns to PetView
                    val activity = context as? Activity
                    val resultIntent = Intent().apply {
                        putExtra(EXTRA_PET, pet)
                    }
                    // 2. Set the result code to OK
                    activity?.setResult(Activity.RESULT_OK, resultIntent)
                    // 3. Finish the activity
                    activity?.finish()
                }
            ) {
                Text(">")
            }
        }
    }
}

@Composable
fun MineTimer(pet: PetModel) {

    LaunchedEffect(Unit) {
        while (pet.isWorking == true) {
            delay(3000L) // Wait 3 seconds (3000 milliseconds)
            if (pet.petLove > 0) {
                pet.petLove -= 10
            }
            if (pet.petEnergy > 0) {
                pet.petEnergy -= 10
            }
            if (pet.petHunger> 0) {
                pet.petHunger -= 10
            }
            if (pet.petThirst > 0) {
                pet.petThirst -= 10
            }
        }
    }

*/}