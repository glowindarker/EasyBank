package com.easybank.presentation.home

import androidx.annotation.StringRes
import com.easybank.domain.model.User

data class HomeUiState(
    val isLoading: Boolean = false,
    val user: User? = null,
    val accounts: List<AccountUiItem> = emptyList(),
    @param:StringRes val errorRes: Int? = null
)

data class AccountUiItem(
    val id: String,
    @param:StringRes val titleRes: Int,
    val maskedNumber: String,
    val balance: String
)
