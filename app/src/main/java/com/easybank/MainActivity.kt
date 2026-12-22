package com.easybank

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.easybank.presentation.MainViewModel
import com.easybank.presentation.navigation.EasyBankNavHost
import com.easybank.ui.theme.EasyBankTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setKeepOnScreenCondition {
            mainViewModel.initialIsLoggedIn.value == null
        }

        enableEdgeToEdge()
        setContent {
            EasyBankTheme {
                val isLoggedIn by mainViewModel.initialIsLoggedIn.collectAsStateWithLifecycle()
                isLoggedIn?.let {
                    EasyBankNavHost(
                        isLoggedIn = it,
                        onLogout = { mainViewModel.logout() }
                    )
                }
            }
        }
    }
}
