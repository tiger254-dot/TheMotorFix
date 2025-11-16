package com.example.themotorfix.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.themotorfix.ui.screens.AdminProfileScreen
import com.example.themotorfix.ui.screens.UserDashboardScreen
import com.example.themotorfix.ui.screens.MechanicProfileScreenWrapper
import com.example.themotorfix.ui.screens.StoreScreen
import com.example.themotorfix.ui.screens.ProductDetailScreenWrapper
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController

/**
 * AppNavHost wired to your existing screen composables.
 *
 * Routes used:
 *  - adminProfile
 *  - userDashboard
 *  - mechanicList         (mechanic list / wrapper)
 *  - mechanicProfile/{mechanicId}   (detailed mechanic screen)
 *  - store
 *  - product/{productId}  (product detail)
 *
 * Note: screens used here must accept a NavController parameter. That matches the screens you've posted.
 */
@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "userDashboard",
        modifier = modifier
    ) {
        // Admin upload screen
        composable("adminProfile") {
            AdminProfileScreen(navController)
        }

        // User dashboard (list of mechanics)
        composable("userDashboard") {
            UserDashboardScreen(navController)
        }

        // Mechanic list (wrapper showing mechanics)
        // note: used route name "mechanicList" so it's distinct from detail route
        composable("mechanicList") {
            MechanicProfileScreenWrapper(navController)
        }

        // Mechanic detail: use mechanicId when navigating to this route
        composable(
            "mechanicProfile/{mechanicId}",
            arguments = listOf(navArgument("mechanicId") { type = NavType.StringType })
        ) { backStackEntry ->
            val mechanicId = backStackEntry.arguments?.getString("mechanicId")
            // If you have a separate detailed screen that accepts mechanicId, call it here.
            // For now we reuse the wrapper (which fetches all mechanics). If you want, replace
            // with a MechanicDetailScreen(navController, mechanicId)
            MechanicProfileScreenWrapper(navController)
        }

        // Store home
        composable("store") {
            StoreScreen(navController)
        }

        // Product detail screen (productId argument)
        composable(
            "product/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")
            ProductDetailScreenWrapper(navController)
        }
    }
}
