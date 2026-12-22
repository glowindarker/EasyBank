package com.easybank.domain.repository

import com.easybank.domain.model.User
import com.easybank.network.NetworkResult

interface UserRepository {
    suspend fun getUser(): NetworkResult<User>
}
