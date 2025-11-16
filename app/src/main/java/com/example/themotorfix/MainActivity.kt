package com.example.themotorfix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.themotorfix.navigation.AppNavHost
import com.example.themotorfix.ui.theme.TheMotorFixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TheMotorFixTheme {
                val navController = rememberNavController()
                var selectedTab by remember { mutableStateOf("userDashboard") }

                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            tonalElevation = 8.dp
                        ) {
                            NavigationBarItem(
                                selected = selectedTab == "userDashboard",
                                onClick = {
                                    selectedTab = "userDashboard"
                                    navController.navigate("userDashboard") {
                                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(Icons.Default.Home, contentDescription = "Dashboard") },
                                label = { Text("Dashboard") }
                            )

                            NavigationBarItem(
                                selected = selectedTab == "mechanicProfileList",
                                onClick = {
                                    selectedTab = "mechanicProfileList"
                                    // navigate to mechanic list (wrapper)
                                    navController.navigate("mechanicList") {
                                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(Icons.Default.Build, contentDescription = "Mechanics") },
                                label = { Text("Mechanics") }
                            )

                            NavigationBarItem(
                                selected = selectedTab == "store",
                                onClick = {
                                    selectedTab = "store"
                                    navController.navigate("store") {
                                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Store") },
                                label = { Text("Store") }
                            )
                        }
                    }
                ) { innerPadding ->
                    // Pass padding so NavHost content isn't hidden behind the bottom bar
                    AppNavHost(
                        navController = navController,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
