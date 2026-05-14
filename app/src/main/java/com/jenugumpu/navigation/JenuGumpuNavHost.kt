package com.jenugumpu.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jenugumpu.ui.screens.*
import com.jenugumpu.utils.FirebaseAuthHelper

@Composable
fun JenuGumpuNavHost(
    navController: NavHostController = rememberNavController()
) {
    val context = LocalContext.current
    val authHelper = remember { FirebaseAuthHelper(context) }
    val startDest = if (authHelper.isLoggedIn) NavRoutes.DASHBOARD else NavRoutes.LANDING

    NavHost(
        navController = navController,
        startDestination = startDest
    ) {
        composable(NavRoutes.LANDING) {
            LandingScreen(
                onGetStarted = { navController.navigate(NavRoutes.REGISTER) },
                onLogin = { navController.navigate(NavRoutes.LOGIN) },
                onRegister = { navController.navigate(NavRoutes.REGISTER) }
            )
        }
        composable(NavRoutes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.LANDING) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(NavRoutes.REGISTER) }
            )
        }
        composable(NavRoutes.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.LANDING) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.navigate(NavRoutes.LOGIN) }
            )
        }
        composable(NavRoutes.DASHBOARD) {
            DashboardScreen(
                onNavigate = { route -> navController.navigate(route) },
                onLogout = {
                    authHelper.logout()
                    navController.navigate(NavRoutes.LANDING) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(NavRoutes.HARVEST_LOG) {
            HarvestLogScreen(onBack = { navController.popBackStack() })
        }
        composable(NavRoutes.HONEY_GRADING) {
            HoneyGradingScreen(onBack = { navController.popBackStack() })
        }
        composable(NavRoutes.PRICE_MONITOR) {
            PriceMonitorScreen(onBack = { navController.popBackStack() })
        }
        composable(NavRoutes.BATCH_TRACKER) {
            BatchTrackerScreen(onBack = { navController.popBackStack() })
        }
        composable(NavRoutes.PROFIT_CALCULATOR) {
            ProfitCalculatorScreen(onBack = { navController.popBackStack() })
        }
        composable(NavRoutes.COLLECTIVE_STOCK) {
            CollectiveStockScreen(onBack = { navController.popBackStack() })
        }
    }
}
