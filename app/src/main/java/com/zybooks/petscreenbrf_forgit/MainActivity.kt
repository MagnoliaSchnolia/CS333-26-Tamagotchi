package com.zybooks.petscreenbrf_forgit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.zybooks.petscreenbrf_forgit.ui.theme.PetScreenBRF_forGitTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PetScreenBRF_forGitTheme() {
                //One database for the whole app
                val database = Database(this)

               // Scaffold(modifier = Modifier.fillMaxSize()) {//innerPadding ->
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        NavGraph()
                    }
                    //PetScreenVisuals(modifier = Modifier.padding(innerPadding))
                //}


                //Create all viewmodels
                // val lumberViewModel = LumberViewModelClass(database)


                /*val lumberViewModel = LumberViewModelClass(database)

                Surface(
                        modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
                ) {
                FarmingAppScreen(lumberViewModel)
                }*/
            }
        }
    }
}



/*@Preview(showBackground = true)
@Composable
fun ScreenPreview() {
    PetScreenBRF_forGitTheme {
        PetScreenVisuals()
    }
}*/