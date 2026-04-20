package com.example.lab4mobile.presentation.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowHeightSizeClass
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lab4mobile.R
import com.example.lab4mobile.navigation.AppNavGraph
import com.example.lab4mobile.navigation.BottomNavItem
import com.example.lab4mobile.navigation.Routes
import com.example.lab4mobile.ui.components.AppDrawer
import com.example.lab4mobile.ui.components.AppTopBar
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
    windowSizeClass: WindowSizeClass,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    currentLanguage: String,
    onLanguageChange: (String) -> Unit
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val isCompactHeight = windowSizeClass.heightSizeClass == WindowHeightSizeClass.Compact
    val isPermanentDrawer = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded && !isCompactHeight

    val canNavigateBack = navController.previousBackStackEntry != null &&
            currentDestination?.route != Routes.Home.route &&
            currentDestination?.route != Routes.About.route &&
            currentDestination?.route != Routes.Settings.route

    val onNavigate: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    if (isPermanentDrawer) {
        PermanentNavigationDrawer(
            drawerContent = {
                AppDrawer(
                    onNavigate = onNavigate,
                    onCloseDrawer = { }
                )
            }
        ) {
            MainContent(
                navController = navController,
                currentDestination = currentDestination,
                canNavigateBack = canNavigateBack,
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,
                currentLanguage = currentLanguage,
                onLanguageChange = onLanguageChange,
                onToggleDrawer = { },
                showNavigationIcon = false,
                isCompactHeight = isCompactHeight
            )
        }
    } else {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                AppDrawer(
                    onNavigate = onNavigate,
                    onCloseDrawer = { scope.launch { drawerState.close() } }
                )
            }
        ) {
            MainContent(
                navController = navController,
                currentDestination = currentDestination,
                canNavigateBack = canNavigateBack,
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,
                currentLanguage = currentLanguage,
                onLanguageChange = onLanguageChange,
                onToggleDrawer = {
                    scope.launch {
                        if (drawerState.isOpen) drawerState.close() else drawerState.open()
                    }
                },
                showNavigationIcon = true,
                isCompactHeight = isCompactHeight
            )
        }
    }
}

@Composable
fun MainContent(
    navController: androidx.navigation.NavHostController,
    currentDestination: androidx.navigation.NavDestination?,
    canNavigateBack: Boolean,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    currentLanguage: String,
    onLanguageChange: (String) -> Unit,
    onToggleDrawer: () -> Unit,
    showNavigationIcon: Boolean,
    isCompactHeight: Boolean
) {
    Scaffold(
        topBar = {
            val titleRes = when (currentDestination?.route) {
                Routes.About.route -> R.string.nav_about
                Routes.Settings.route -> R.string.nav_settings
                Routes.Category.route -> R.string.recommendations
                Routes.Details.route -> R.string.details
                else -> R.string.app_name
            }
            AppTopBar(
                title = stringResource(titleRes),
                canNavigateBack = canNavigateBack,
                onNavigationIconClick = {
                    if (canNavigateBack) {
                        navController.navigateUp()
                    } else if (showNavigationIcon) {
                        onToggleDrawer()
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
            ) {
                BottomNavItem.items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(stringResource(item.titleRes)) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        alwaysShowLabel = !isCompactHeight,
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        AppNavGraph(
            navController = navController,
            isDarkTheme = isDarkTheme,
            onThemeChange = onThemeChange,
            currentLanguage = currentLanguage,
            onLanguageChange = onLanguageChange,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
