package com.easybank.presentation.user

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easybank.R
import com.easybank.domain.usecase.GetUserUseCase
import com.easybank.network.NetworkError
import com.easybank.network.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(UserUiState(isLoading = true))
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    init {
        loadUser()
    }

    internal fun retry() {
        loadUser()
    }

    private fun loadUser() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorRes = null) }

            when (val result = getUserUseCase()) {
                is NetworkResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            user = result.data,
                            errorRes = null
                        )
                    }
                }

                is NetworkResult.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorRes = result.error.toMessageRes()
                        )
                    }
                }
            }
        }
    }
}

@StringRes
private fun NetworkError.toMessageRes(): Int = when (this) {
    NetworkError.NO_INTERNET -> R.string.error_no_internet
    NetworkError.TIMEOUT -> R.string.error_timeout
    NetworkError.UNAUTHORIZED -> R.string.error_unauthorized
    NetworkError.NOT_FOUND -> R.string.error_not_found
    NetworkError.SERVER_ERROR -> R.string.error_server
    NetworkError.SERIALIZATION -> R.string.error_serialization
    NetworkError.EMPTY_RESPONSE -> R.string.error_empty_response
    NetworkError.UNKNOWN -> R.string.error_unknown
}
