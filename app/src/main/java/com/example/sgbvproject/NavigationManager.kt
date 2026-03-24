package com.example.sgbvproject

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sgbvproject.ui.theme.SGBVProjectTheme

@Composable
fun NavigationManager(metricDao: AdminMetricDao, adminDao: AdminDao) {
    val navController: NavHostController = rememberNavController()
    SGBVProjectTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            NavHost(navController = navController, startDestination = "home") {
                composable("home")           { HomeScreen(navController) }
                composable("report")         { ReportScreen(navController) }
                composable("emergency")      { EmergencyScreen(navController) }
                composable("help")           { HelpScreen(navController) }
                composable("learn")          { LearnScreen(navController) }
                composable("login")          { AdminLoginScreen(navController, adminDao) }
                composable("admin") {
                    if (AdminSession.isLoggedIn()) AdminScreen(navController, metricDao)
                    else navController.navigate("login")
                }
                composable("changePassword") { ChangePasswordScreen(navController, adminDao) }
                composable("forgotPassword") { ForgotPasswordScreen(navController, adminDao) }
            }
        }
    }
}
