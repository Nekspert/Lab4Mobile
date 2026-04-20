package com.example.lab4mobile.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.lab4mobile.presentation.about.AboutScreen
import com.example.lab4mobile.presentation.category.CategoryScreen
import com.example.lab4mobile.presentation.details.DetailsScreen
import com.example.lab4mobile.presentation.home.HomeScreen
import com.example.lab4mobile.presentation.settings.SettingsScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    currentLanguage: String,
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Home.route,
        modifier = modifier
    ) {
        composable(Routes.Home.route) {
            HomeScreen(
                onCategoryClick = { categoryId ->
                    navController.navigate(Routes.Category.createRoute(categoryId))
                }
            )
        }
        composable(
            route = Routes.Category.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId")
            CategoryScreen(
                categoryId = categoryId,
                onRecommendationClick = { recommendationId ->
                    navController.navigate(Routes.Details.createRoute(recommendationId))
                }
            )
        }
        composable(
            route = Routes.Details.route,
            arguments = listOf(navArgument("recommendationId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recommendationId = backStackEntry.arguments?.getInt("recommendationId")
            DetailsScreen(recommendationId = recommendationId)
        }
        composable(Routes.About.route) {
            AboutScreen()
        }
        composable(Routes.Settings.route) {
            SettingsScreen(
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,
                currentLanguage = currentLanguage,
                onLanguageChange = onLanguageChange
            )
        }
    }
}
