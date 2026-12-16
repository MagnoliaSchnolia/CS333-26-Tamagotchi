package com.practice.idlelumberfarm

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
import com.practice.idlelumberfarm.ui.theme.IdleLumberFarmTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            //One database for the whole app
            //val database = Database(this)

            //Create all viewmodels
            //val lumberViewModel = LumberViewModelClass(database)

            //changed to call application instead of the database
            val lumberViewModel = LumberViewModelClass(application)


            IdleLumberFarmTheme {
              Surface(
                  modifier = Modifier.fillMaxSize(),
                  color = MaterialTheme.colorScheme.background
              ) {
                  FarmingAppScreen(lumberViewModel)
              }
            }
        }
    }
}

