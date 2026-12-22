package com.easybank.network

import com.easybank.data.remote.dto.UserDto
import retrofit2.http.GET

interface UserApiService {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}
