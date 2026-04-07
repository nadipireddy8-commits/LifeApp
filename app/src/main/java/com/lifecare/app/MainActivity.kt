package com.lifecare.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lifecare.app.ui.theme.LifeCareTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LifeCareTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // TODO: Permissions check and onboarding
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val items = listOf(
        NavItem("home", "Home", Icons.Filled.Home),
        NavItem("log", "Log", Icons.Filled.AddCircle),
        NavItem("status", "Status", Icons.Filled.Favorite),
        NavItem("dashboard", "Dashboard", Icons.Filled.BarChart),
        NavItem("goals", "Goals", Icons.Filled.Flag),
        NavItem("chat", "Chat", Icons.Filled.ChatBubble)
    )
    
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen() }
            composable("log") { LogActionScreen() }
            composable("status") { StatusScreen() }
            composable("dashboard") { DashboardScreen() }
            composable("goals") { GoalsScreen() }
            composable("chat") { ChatScreen() }
        }
    }
}

@Preview
@Composable
fun DefaultPreview() {
    LifeCareTheme {
        AppNavigation()
    }
}

