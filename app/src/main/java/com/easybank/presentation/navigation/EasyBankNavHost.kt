package com.easybank.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.easybank.presentation.components.EasyBankText
import com.easybank.presentation.home.HomeScreen
import com.easybank.presentation.login.LoginScreen
import com.easybank.presentation.profile.ProfileScreen
import com.easybank.presentation.user.UserViewModel

@Composable
fun EasyBankNavHost(
    isLoggedIn: Boolean,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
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
            MainTabContainer(
                onLogout = {
                    onLogout()
                    navController.navigate(LoginRoute) {
                        popUpTo(MainRoute) { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
private fun MainTabContainer(
    onLogout: () -> Unit,
    userViewModel: UserViewModel = hiltViewModel()
) {
    val tabNavController = rememberNavController()
    val userUiState by userViewModel.uiState.collectAsStateWithLifecycle()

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
                HomeScreen(
                    userUiState = userUiState,
                    onRetry = { userViewModel.retry() }
                )
            }
            composable<PaymentsRoute> {
                PlaceholderScreen(name = "Payments")
            }
            composable<CardsRoute> {
                PlaceholderScreen(name = "Cards")
            }
            composable<ProfileRoute> {
                ProfileScreen(
                    userUiState = userUiState,
                    onRetry = { userViewModel.retry() },
                    onLogout = onLogout
                )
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
        EasyBankText(text = name)
    }
}
