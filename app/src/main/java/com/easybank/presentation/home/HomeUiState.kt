package com.easybank.presentation.home

import androidx.annotation.StringRes

data class HomeUiState(
    val accounts: List<AccountUiItem> = emptyList()
)

data class AccountUiItem(
    val id: String,
    @param:StringRes val titleRes: Int,
    val maskedNumber: String,
    val balance: String
)
