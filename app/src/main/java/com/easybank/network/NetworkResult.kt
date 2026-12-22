package com.easybank.network

import com.google.gson.JsonParseException
import retrofit2.HttpException
import java.net.SocketTimeoutException

sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>
    data class Error(val error: NetworkError) : NetworkResult<Nothing>
}

enum class NetworkError {
    NO_INTERNET,//TODO
    TIMEOUT,
    UNAUTHORIZED,
    NOT_FOUND,
    SERVER_ERROR,
    SERIALIZATION,
    EMPTY_RESPONSE,
    UNKNOWN
}

suspend fun <T> safeApiCall(apiCall: suspend () -> T): NetworkResult<T> {
    return try {
        NetworkResult.Success(apiCall())
    } catch (e: SocketTimeoutException) {
        NetworkResult.Error(NetworkError.TIMEOUT)
    } catch (e: HttpException) {
        val error = when (e.code()) {
            401 -> NetworkError.UNAUTHORIZED
            404 -> NetworkError.NOT_FOUND
            in 500..599 -> NetworkError.SERVER_ERROR
            else -> NetworkError.UNKNOWN
        }
        NetworkResult.Error(error)
    } catch (e: JsonParseException) {
        NetworkResult.Error(NetworkError.SERIALIZATION)
    } catch (e: Exception) {
        NetworkResult.Error(NetworkError.UNKNOWN)
    }
}
