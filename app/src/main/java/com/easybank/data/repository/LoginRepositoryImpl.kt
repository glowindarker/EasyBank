package com.easybank.data.repository

import com.easybank.domain.model.LoginError
import com.easybank.domain.model.LoginResult
import com.easybank.domain.repository.LoginRepository
import javax.inject.Inject

class LoginRepositoryImpl @Inject constructor() : LoginRepository {

    override fun login(username: String, password: String): LoginResult {
        return if (username == MOCK_USERNAME && password == MOCK_PASSWORD) {
            LoginResult.Success
        } else {
            LoginResult.Error(LoginError.INVALID_CREDENTIALS)
        }
    }

    private companion object {
        const val MOCK_USERNAME = "testuser"
        const val MOCK_PASSWORD = "Password123"
    }
}
