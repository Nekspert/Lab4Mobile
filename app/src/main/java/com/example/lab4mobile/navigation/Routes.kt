package com.example.lab4mobile.navigation

import androidx.annotation.StringRes
import com.example.lab4mobile.R

sealed class Routes(val route: String, @StringRes val resourceId: Int) {
    object Home : Routes("home", R.string.nav_home)
    object Category : Routes("category/{categoryId}", R.string.categories) {
        fun createRoute(categoryId: Int) = "category/$categoryId"
    }
    object Details : Routes("details/{recommendationId}", R.string.details) {
        fun createRoute(recommendationId: Int) = "details/$recommendationId"
    }
    object About : Routes("about", R.string.nav_about)
    object Settings : Routes("settings", R.string.nav_settings)
}
