package com.example.etemovie.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.etemovie.ui.screens.MovieDetailsScreen
import com.example.etemovie.ui.screens.MovieScreen
import com.example.etemovie.ui.screens.RentalScreen
import com.example.etemovie.viewmodel.MovieViewModel

sealed class Screen(val route: String) {
    object Movies : Screen("movies")
    object Rentals : Screen("rentals")
    object Details : Screen("details/{movieId}") {
        fun createRoute(movieId: Int) = "details/$movieId"
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val viewModel: MovieViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Movies.route
    ) {
        composable(Screen.Movies.route) {
            MovieScreen(
                viewModel = viewModel,
                onNavigateToDetails = { movieId -> 
                    navController.navigate(Screen.Details.createRoute(movieId))
                },
                onNavigateToRentals = { navController.navigate(Screen.Rentals.route) }
            )
        }
        composable(Screen.Rentals.route) {
            RentalScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
            MovieDetailsScreen(
                movieId = movieId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
