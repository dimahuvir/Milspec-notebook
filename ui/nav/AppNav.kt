package com.devnotebook.milspec.ui.nav

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SnippetFolder
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.devnotebook.milspec.ui.screens.ArchiveScreen
import com.devnotebook.milspec.ui.screens.DashboardScreen
import com.devnotebook.milspec.ui.screens.LogScreen
import com.devnotebook.milspec.ui.screens.QuickNoteScreen
import com.devnotebook.milspec.ui.screens.ReferenceScreen
import com.devnotebook.milspec.ui.screens.SettingsScreen
import com.devnotebook.milspec.ui.screens.VaultScreen
import com.devnotebook.milspec.ui.theme.Gunmetal
import com.devnotebook.milspec.ui.theme.ODGreen
import com.devnotebook.milspec.ui.theme.StencilYellow
import com.devnotebook.milspec.vm.NoteViewModel

enum class Screen(val route: String, val label: String, val icon: ImageVector) {
    DASHBOARD("dashboard", "ШТАБ", Icons.Filled.Home),
    QUICK("quick", "ЗАМЕТКА", Icons.Filled.Edit),
    LOG("log", "ЖУРНАЛ", Icons.Filled.SnippetFolder),
    REFERENCE("reference", "СПРАВ", Icons.Filled.MenuBook),
    ARCHIVE("archive", "АРХИВ", Icons.Filled.SnippetFolder),
    VAULT("vault", "ШИФР", Icons.Filled.Lock),
    SETTINGS("settings", "НАСТР", Icons.Filled.Settings)
}

@Composable
fun AppNav() {
    val nav = rememberNavController()
    val vm: NoteViewModel = viewModel()
    val items = listOf(Screen.DASHBOARD, Screen.QUICK, Screen.LOG, Screen.REFERENCE, Screen.SETTINGS)

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Gunmetal) {
                val backStack by nav.currentBackStackEntryAsState()
                val current = backStack?.destination
                items.forEach { s ->
                    val selected = current?.hierarchy?.any { it.route == s.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = { nav.navigate(s.route) { launchSingleTop = true } },
                        icon = { Icon(s.icon, contentDescription = s.label) },
                        label = { Text(s.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Gunmetal,
                            selectedTextColor = StencilYellow,
                            indicatorColor = StencilYellow,
                            unselectedIconColor = StencilYellow.copy(alpha = 0.6f),
                            unselectedTextColor = StencilYellow.copy(alpha = 0.6f)
                        )
                    )
                }
            }
        }
    ) { pad ->
        NavHost(navController = nav, startDestination = Screen.DASHBOARD.route, modifier = Modifier.padding(pad)) {
            composable(Screen.DASHBOARD.route) { DashboardScreen(vm) }
            composable(Screen.QUICK.route) { QuickNoteScreen(vm) }
            composable(Screen.LOG.route) { LogScreen(vm) }
            composable(Screen.REFERENCE.route) { ReferenceScreen() }
            composable(Screen.ARCHIVE.route) { ArchiveScreen(vm) }
            composable(Screen.VAULT.route) { VaultScreen() }
            composable(Screen.SETTINGS.route) { SettingsScreen() }
        }
    }
}
