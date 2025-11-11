package com.example.examen_app.ui.screen.main

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examen_app.ui.screen.auth.LoginScreen
import com.example.examen_app.ui.screen.auth.RegisterScreen

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN,
        modifier = modifier
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = { },
                onGoToSignup = { navController.navigate(Routes.SIGNUP) }
            )
        }
        composable(Routes.SIGNUP) {
            RegisterScreen(
                onGoBack = { navController.popBackStack() }
            )
        }
    }
}
