package com.example.lab4mobile.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.lab4mobile.R

sealed class BottomNavItem(
    val titleRes: Int,
    val icon: ImageVector,
    val route: String
) {
    object Home : BottomNavItem(R.string.nav_home, Icons.Default.Home, Routes.Home.route)
    object About : BottomNavItem(R.string.nav_about, Icons.Default.Info, Routes.About.route)
    object Settings :
        BottomNavItem(R.string.nav_settings, Icons.Default.Settings, Routes.Settings.route)

    companion object {
        val items = listOf(Home, About, Settings)
    }
}
