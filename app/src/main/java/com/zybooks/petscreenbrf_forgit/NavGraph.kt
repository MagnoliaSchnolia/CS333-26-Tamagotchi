package com.zybooks.petscreenbrf_forgit

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun NavGraph(){
    //NavController - automatically updates the navigation graph
    val navController = rememberNavController()

    //NavHost - automatically adds functionality to the navgraph
    NavHost(navController = navController, startDestination = "pet-screen"){
        navigationGraph(navController = navController)
    }
}


//NavGraph - object that holds all screens together
fun NavGraphBuilder.navigationGraph(navController: NavController){


    composable("pet-screen"){
        val context = LocalContext.current
        val petViewModel: PetViewModel = viewModel{PetViewModel(Database(context))}
        PetScreenVisuals(petViewModel, navController)
    }

    composable("lumber-screen/{workingPet}"){
        val context = LocalContext.current
        val lumberViewModel: LumberViewModelClass = viewModel{LumberViewModelClass(Database(context))}
        val workingPetID = it.arguments?.getInt("workingPet")
        FarmingAppScreen(lumberViewModel, navController, workingPetID)
    }

    composable("shop-screen"){
        val context = LocalContext.current
        val ShopViewModel: ShopViewModelClass = viewModel{ShopViewModelClass(Database(context))}
        ShopLayout(ShopViewModel, navController, "Player")
    }

    composable("options-screen"){
        OptionsLayout(navController, "Player")
    }
}


//Destination