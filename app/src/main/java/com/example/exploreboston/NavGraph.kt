package com.example.exploreboston

import CategoriesScreen
import DetailScreen
import HomeScreen
import ListScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.compose.ui.Modifier

@Composable
fun NavGraph(
    navController: NavHostController,
    onTitleChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Home.route,
        modifier = modifier
    ) {
        composable(Routes.Home.route) {
            onTitleChange("Explore Boston")
            HomeScreen(navController)
        }
        composable(Routes.Categories.route) {
            onTitleChange("Categories")
            CategoriesScreen(navController)
        }
        composable(
            route = Routes.List.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            onTitleChange("$category List")
            ListScreen(navController, category)
        }
        composable(
            route = Routes.Detail.route,
            arguments = listOf(
                navArgument("category") { type = NavType.StringType },
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: ""
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            onTitleChange("$category Details")
            DetailScreen(navController, category, id)
        }
    }
}
