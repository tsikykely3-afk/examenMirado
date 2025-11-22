package com.example.pharmapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pharmapp.ui.screens.MedicamentDetailScreen
import com.example.pharmapp.ui.screens.PharmacieDetailScreen
import com.example.pharmapp.ui.screens.PharmacieListScreen

sealed class Screen(val route: String) {
    object PharmacieList : Screen("pharmacie_list")
    object PharmacieDetail : Screen("pharmacie_detail/{id}") {
        fun createRoute(id: Long) = "pharmacie_detail/$id"
    }
    object MedicamentDetail : Screen("medicament_detail/{id}") {
        fun createRoute(id: Long) = "medicament_detail/$id"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.PharmacieList.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.PharmacieList.route) {
            PharmacieListScreen(
                onPharmacieClick = { id ->
                    navController.navigate(Screen.PharmacieDetail.createRoute(id))
                }
            )
        }
        composable(Screen.PharmacieDetail.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toLongOrNull() ?: 0L
            PharmacieDetailScreen(
                pharmacieId = id,
                onBackClick = { navController.popBackStack() },
                onMedicamentClick = { medicamentId ->
                    navController.navigate(Screen.MedicamentDetail.createRoute(medicamentId))
                }
            )
        }
        composable(Screen.MedicamentDetail.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toLongOrNull() ?: 0L
            MedicamentDetailScreen(
                medicamentId = id,
                onBackClick = { navController.popBackStack() },
                onEditClick = { }
            )
        }
    }
}


