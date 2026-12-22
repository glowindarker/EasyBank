package com.easybank.presentation.user

import androidx.annotation.StringRes
import com.easybank.domain.model.User

data class UserUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val user: User? = null,
    @param:StringRes val errorRes: Int? = null,
    @param:StringRes val refreshErrorRes: Int? = null
)
