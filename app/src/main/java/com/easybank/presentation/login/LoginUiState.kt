package com.easybank.presentation.login

import androidx.annotation.StringRes

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    @param:StringRes val usernameErrorRes: Int? = null,
    @param:StringRes val passwordErrorRes: Int? = null,
    @param:StringRes val loginErrorRes: Int? = null,
    val isLoginSuccess: Boolean = false
)
