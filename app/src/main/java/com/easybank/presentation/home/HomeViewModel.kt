package com.easybank.presentation.home

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easybank.R
import com.easybank.domain.model.AccountType
import com.easybank.domain.model.BankAccount
import com.easybank.domain.usecase.GetAccountsUseCase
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
class HomeViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val getAccountsUseCase: GetAccountsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    internal fun retry() {
        loadHomeData()
    }

    private fun loadHomeData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorRes = null) }

            when (val result = getUserUseCase()) {
                is NetworkResult.Success -> {
                    val accountItems = getAccountsUseCase().map { it.toUiItem() }
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            user = result.data,
                            accounts = accountItems,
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

private fun BankAccount.toUiItem(): AccountUiItem = AccountUiItem(
    id = id,
    titleRes = type.toTitleRes(),
    maskedNumber = maskedNumber,
    balance = balance
)

@StringRes
private fun AccountType.toTitleRes(): Int = when (this) {
    AccountType.CURRENT -> R.string.home_account_current
    AccountType.SAVINGS -> R.string.home_account_savings
    AccountType.CREDIT_CARD -> R.string.home_account_credit_card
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
