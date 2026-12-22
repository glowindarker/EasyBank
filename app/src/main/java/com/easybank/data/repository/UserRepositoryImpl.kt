package com.easybank.data.repository

import com.easybank.data.mapper.toDomain
import com.easybank.domain.model.User
import com.easybank.domain.repository.UserRepository
import com.easybank.network.NetworkChecker
import com.easybank.network.NetworkError
import com.easybank.network.NetworkResult
import com.easybank.network.UserApiService
import com.easybank.network.safeApiCall
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userApiService: UserApiService,
    private val networkChecker: NetworkChecker
) : UserRepository {

    override suspend fun getUser(): NetworkResult<User> {
        return when (val result = safeApiCall(networkChecker) { userApiService.getUsers() }) {
            is NetworkResult.Success -> {
                val firstUser = result.data.firstOrNull()
                firstUser?.let {
                    NetworkResult.Success(it.toDomain())
                } ?: NetworkResult.Error(NetworkError.EMPTY_RESPONSE)
            }

            is NetworkResult.Error -> result
        }
    }
}
