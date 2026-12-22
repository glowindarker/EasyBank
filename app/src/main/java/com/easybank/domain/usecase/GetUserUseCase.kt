package com.easybank.domain.usecase

import com.easybank.domain.model.User
import com.easybank.domain.repository.UserRepository
import com.easybank.network.NetworkResult
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(): NetworkResult<User> = userRepository.getUser()
}
