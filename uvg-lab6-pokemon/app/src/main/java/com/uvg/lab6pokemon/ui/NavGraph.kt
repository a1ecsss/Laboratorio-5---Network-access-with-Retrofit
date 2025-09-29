package com.uvg.lab6pokemon.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNav() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "list") {
        composable("list") {
            val vm: MainViewModel = viewModel(factory = MainVMFactory())
            PokemonListScreen(
                viewModel = vm,
                onClick = { name -> nav.navigate("detail/$name") }
            )
        }
        composable(
            route = "detail/{name}",
            arguments = listOf(navArgument("name") { type = NavType.StringType })
        ) { backStack ->
            val name = backStack.arguments?.getString("name")!!
            val vm: DetailViewModel = viewModel(factory = DetailVMFactory())
            DetailScreen(name = name, viewModel = vm, onBack = { nav.popBackStack() })
        }
    }
}
