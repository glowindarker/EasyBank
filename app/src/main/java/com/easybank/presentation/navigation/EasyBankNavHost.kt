package com.easybank.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.easybank.presentation.home.HomeScreen
import com.easybank.presentation.login.LoginScreen

@Composable
fun EasyBankNavHost(
    modifier: Modifier = Modifier,
    isLoggedIn: Boolean = true
) {
    val navController = rememberNavController()
    // TODO , isLoggedIn can come from DataStore to open Home directly when signed in.
    val startDestination: Any = if (isLoggedIn) MainRoute else LoginRoute

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable<LoginRoute> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(MainRoute) {
                        popUpTo(LoginRoute) { inclusive = true }
                    }
                }
            )
        }

        composable<MainRoute> {
            MainTabContainer()
        }
    }
}

@Composable
private fun MainTabContainer() {
    val tabNavController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = { BottomNavBar(tabNavController) }
    ) { innerPadding ->
        NavHost(
            navController = tabNavController,
            startDestination = HomeRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<HomeRoute> {
                HomeScreen()
            }
            composable<PaymentsRoute> {
                PlaceholderScreen(name = "Payments")
            }
            composable<CardsRoute> {
                PlaceholderScreen(name = "Cards")
            }
            composable<ProfileRoute> {
                PlaceholderScreen(name = "Profile")
            }
        }
    }
}

@Composable
private fun PlaceholderScreen(
    name: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = name)
    }
}
