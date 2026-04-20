package com.example.lab4mobile.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.lab4mobile.R
import com.example.lab4mobile.navigation.Routes

@Composable
fun AppDrawer(
    onNavigate: (String) -> Unit,
    onCloseDrawer: () -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier.width(dimensionResource(id = R.dimen.drawer_width)),
        drawerContainerColor = MaterialTheme.colorScheme.surface,
        drawerContentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .padding(dimensionResource(id = R.dimen.padding_medium))
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = dimensionResource(id = R.dimen.padding_medium))
            )
            Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_small)))

            NavigationDrawerItem(
                label = { Text(stringResource(R.string.categories)) },
                selected = false,
                onClick = {
                    onNavigate(Routes.Home.route)
                    onCloseDrawer()
                },
                icon = { Icon(Icons.Default.List, contentDescription = null) },
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = MaterialTheme.colorScheme.surface,
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
            NavigationDrawerItem(
                label = { Text(stringResource(R.string.nav_about)) },
                selected = false,
                onClick = {
                    onNavigate(Routes.About.route)
                    onCloseDrawer()
                },
                icon = { Icon(Icons.Default.Info, contentDescription = null) },
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = MaterialTheme.colorScheme.surface,
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
            NavigationDrawerItem(
                label = { Text(stringResource(R.string.nav_settings)) },
                selected = false,
                onClick = {
                    onNavigate(Routes.Settings.route)
                    onCloseDrawer()
                },
                icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = MaterialTheme.colorScheme.surface,
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}
