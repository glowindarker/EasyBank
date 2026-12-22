package com.easybank.domain.usecase

import com.easybank.domain.model.LoginError
import com.easybank.domain.model.LoginResult
import com.easybank.domain.repository.LoginRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val loginRepository: LoginRepository
) {
    operator fun invoke(username: String, password: String): LoginResult {
        val trimmedUsername = username.trim()
        if (trimmedUsername.isEmpty()) {
            return LoginResult.Error(LoginError.EMPTY_USERNAME)
        }
        if (password.isEmpty()) {
            return LoginResult.Error(LoginError.EMPTY_PASSWORD)
        }
        return loginRepository.login(trimmedUsername, password)
    }
}
