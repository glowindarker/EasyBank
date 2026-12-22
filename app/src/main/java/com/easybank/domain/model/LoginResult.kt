package com.easybank.domain.model

sealed interface LoginResult {
    data object Success : LoginResult
    data class Error(val reason: LoginError) : LoginResult
}

enum class LoginError {
    EMPTY_USERNAME,
    EMPTY_PASSWORD,

    INVALID_CREDENTIALS
}
