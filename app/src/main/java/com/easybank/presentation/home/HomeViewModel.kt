package com.easybank.presentation.home

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import com.easybank.R
import com.easybank.domain.model.AccountType
import com.easybank.domain.model.BankAccount
import com.easybank.domain.usecase.GetAccountsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getAccountsUseCase: GetAccountsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadAccounts()
    }

    private fun loadAccounts() {
        val accountItems = getAccountsUseCase().map { it.toUiItem() }
        _uiState.update { it.copy(accounts = accountItems) }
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
