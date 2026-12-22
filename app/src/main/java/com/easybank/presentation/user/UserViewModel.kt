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
        loadUser(isRefresh = false)
    }

    internal fun retry() {
        loadUser(isRefresh = false)
    }

    internal fun refresh() {
        val current = _uiState.value
        if (current.isLoading || current.isRefreshing) return
        loadUser(isRefresh = true)
    }

    internal fun clearRefreshError() {
        _uiState.update { it.copy(refreshErrorRes = null) }
    }

    private fun loadUser(isRefresh: Boolean) {
        viewModelScope.launch {
            _uiState.update {
                if (isRefresh) {
                    it.copy(isRefreshing = true, refreshErrorRes = null)
                } else {
                    it.copy(isLoading = true, errorRes = null, refreshErrorRes = null)
                }
            }

            when (val result = getUserUseCase()) {
                is NetworkResult.Success -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isRefreshing = false,
                            user = result.data,
                            errorRes = null,
                            refreshErrorRes = null
                        )
                    }
                }

                is NetworkResult.Error -> {
                    _uiState.update { state ->
                        if (isRefresh && state.user != null) {
                            state.copy(
                                isRefreshing = false,
                                refreshErrorRes = result.error.toMessageRes()
                            )
                        } else {
                            state.copy(
                                isLoading = false,
                                isRefreshing = false,
                                errorRes = result.error.toMessageRes()
                            )
                        }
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
    NetworkError.EMPTY_RESPONSE -> R.string.error_empty_response
    NetworkError.UNKNOWN -> R.string.error_unknown
}
