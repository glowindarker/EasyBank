package com.easybank.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easybank.R
import com.easybank.domain.model.LoginError
import com.easybank.domain.model.LoginResult
import com.easybank.domain.repository.SessionRepository
import com.easybank.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val sessionRepository: SessionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    internal val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    internal fun onUsernameChange(value: String) {
        _uiState.update {
            it.copy(
                username = value,
                usernameErrorRes = null,
                loginErrorRes = null
            )
        }
    }

    internal fun onPasswordChange(value: String) {
        _uiState.update {
            it.copy(
                password = value,
                passwordErrorRes = null,
                loginErrorRes = null
            )
        }
    }

    internal fun onTogglePasswordVisibility() {
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    internal fun onLoginClick() {
        val current = _uiState.value
        when (val result = loginUseCase(current.username, current.password)) {
            is LoginResult.Success -> {
                viewModelScope.launch {
                    sessionRepository.setLoggedIn(true)
                    _uiState.update { it.copy(isLoginSuccess = true, password = "") }
                }
            }

            is LoginResult.Error -> {
                when (result.reason) {
                    LoginError.EMPTY_USERNAME -> _uiState.update {
                        it.copy(usernameErrorRes = R.string.login_error_empty_username)
                    }

                    LoginError.EMPTY_PASSWORD -> _uiState.update {
                        it.copy(passwordErrorRes = R.string.login_error_empty_password)
                    }

                    LoginError.INVALID_CREDENTIALS -> _uiState.update {
                        it.copy(loginErrorRes = R.string.login_error_invalid_credentials)
                    }
                }
            }
        }
    }
}
