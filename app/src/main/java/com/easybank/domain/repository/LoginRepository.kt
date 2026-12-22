package com.easybank.domain.repository

import com.easybank.domain.model.LoginResult

interface LoginRepository {
    fun login(username: String, password: String): LoginResult
}
