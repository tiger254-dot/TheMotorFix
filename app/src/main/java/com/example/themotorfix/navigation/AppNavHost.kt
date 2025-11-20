package com.example.themotorfix.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.themotorfix.data.AuthViewModel
import com.example.themotorfix.data.MechanicViewModel
import com.example.themotorfix.ui.screens.*
import com.example.themotorfix.ui.screens.SafetyScreen
import com.example.themotorfix.ui.screens.LoginSecurityScreen
import com.example.themotorfix.ui.screens.PrivacyScreen

const val ROUTE_ADD_MECHANIC = "add_mechanic"

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {

    val navController: NavHostController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val mechanicViewModel: MechanicViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()

    Scaffold(
        bottomBar = {
            if (currentRoute in listOf(ROUTE_HOME, ROUTE_SERVICES, ROUTE_ACCOUNT)) {
                NavigationBar(tonalElevation = 8.dp) {
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_HOME,
                        onClick = { navController.navigate(ROUTE_HOME) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.Home, "Home") },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_SERVICES,
                        onClick = { navController.navigate(ROUTE_SERVICES) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.Build, "Services") },
                        label = { Text("Services") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == ROUTE_ACCOUNT,
                        onClick = { navController.navigate(ROUTE_ACCOUNT) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.AccountCircle, "Account") },
                        label = { Text("Account") }
                    )
                }
            }
        },
        floatingActionButton = {
            if (currentRoute == ROUTE_MECHANICS) {
                FloatingActionButton(onClick = { navController.navigate(ROUTE_ADD_MECHANIC) }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Mechanic")
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = ROUTE_SPLASH,
            modifier = modifier.padding(innerPadding)
        ) {

            composable(ROUTE_SPLASH) { SplashScreen(navController) }
            composable(ROUTE_LOGIN) { LoginScreen(navController) }
            composable(ROUTE_REGISTER) { RegisterScreen(navController) }

            composable(ROUTE_HOME) { HomeScreen(navController) }
            composable(ROUTE_SERVICES) { ServicesScreen(navController) }
            composable(ROUTE_GARAGE) { GarageScreen(navController) }
            composable(ROUTE_DIAGNOSTICS) { DiagnosticScreen(navController) }
            composable(ROUTE_MECHANICS) { MechanicsScreen(navController) }
            composable(ROUTE_STORE) { StoreScreen(navController) }
            composable(ROUTE_ADD_MECHANIC) { AddMechanicScreen(navController, mechanicViewModel) }
            composable(ROUTE_CAR_PROBLEM) { CarProblemScreen(navController) }

            accountGraph(navController, authViewModel)

            composable(
                route = "booking/{name}/{price}",
                arguments = listOf(
                    navArgument("name") { defaultValue = "" },
                    navArgument("price") { defaultValue = "" }
                )
            ) { backStackEntry ->
                BookingScreen(
                    navController,
                    backStackEntry.arguments?.getString("name") ?: "",
                    backStackEntry.arguments?.getString("price") ?: ""
                )
            }

            composable(
                route = "payment?name={name}&price={price}",
                arguments = listOf(
                    navArgument("name") { defaultValue = "" },
                    navArgument("price") { defaultValue = "" }
                )
            ) { backStackEntry ->
                PaymentScreen(
                    navController,
                    backStackEntry.arguments?.getString("name") ?: "",
                    backStackEntry.arguments?.getString("price") ?: ""
                )
            }

            composable(
                route = "booking_details/{bookingId}",
                arguments = listOf(
                    navArgument("bookingId") { defaultValue = "" }
                )
            ) { backStackEntry ->
                BookingDetailsScreen(
                    navController,
                    backStackEntry.arguments?.getString("bookingId")
                )
            }

            composable(ROUTE_PROMO_DETAILS) {
                PromoDetailsScreen(
                    onClose = { navController.popBackStack() }
                )
            }
        }
    }
}

fun NavGraphBuilder.accountGraph(navController: NavController, authViewModel: AuthViewModel) {
    navigation(startDestination = "account_main", route = ROUTE_ACCOUNT) {
        composable("account_main") { MechanicAccountScreen(navController, authViewModel) }
        composable(ROUTE_PERSONAL_INFO) { PersonalInfoScreen(navController, authViewModel) }
        composable(ROUTE_SAFETY) { SafetyScreen(navController) }
        composable(ROUTE_LOGIN_SECURITY) { LoginSecurityScreen(navController) }
        composable(ROUTE_PRIVACY) { PrivacyScreen(navController) }
    }
}
