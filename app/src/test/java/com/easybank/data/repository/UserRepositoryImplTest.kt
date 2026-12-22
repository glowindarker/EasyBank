package com.easybank.data.repository

import com.easybank.data.dto.AddressDto
import com.easybank.data.dto.CompanyDto
import com.easybank.data.dto.UserDto
import com.easybank.domain.model.User
import com.easybank.network.NetworkChecker
import com.easybank.network.NetworkError
import com.easybank.network.NetworkResult
import com.easybank.network.UserApiService
import com.google.gson.JsonParseException
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.net.SocketTimeoutException

class UserRepositoryImplTest {

    private lateinit var userApiService: UserApiService
    private lateinit var networkChecker: NetworkChecker
    private lateinit var userRepository: UserRepositoryImpl

    @Before
    fun setUp() {
        userApiService = mockk()
        networkChecker = mockk()
        userRepository = UserRepositoryImpl(userApiService, networkChecker)
    }

    @Test
    fun `no internet returns NO_INTERNET and does not call api`() = runTest {
        every { networkChecker.isConnected() } returns false

        val result = userRepository.getUser()

        assertEquals(NetworkResult.Error(NetworkError.NO_INTERNET), result)
        coVerify(exactly = 0) { userApiService.getUsers() }
    }

    @Test
    fun `api returns users returns first user mapped to domain`() = runTest {
        every { networkChecker.isConnected() } returns true
        val dtoList = listOf(
            UserDto(
                id = 1,
                name = "Leanne Graham",
                username = "Bret",
                email = "leanne@example.com",
                phone = "1234567890",
                website = "hildegard.org",
                address = AddressDto(city = "Gwenborough"),
                company = CompanyDto(name = "Romaguera-Crona")
            ),
            UserDto(
                id = 2,
                name = "Ervin Howell",
                username = "Antonette",
                email = "ervin@example.com"
            )
        )
        coEvery { userApiService.getUsers() } returns dtoList

        val result = userRepository.getUser()

        val expected = User(
            id = 1,
            name = "Leanne Graham",
            username = "Bret",
            email = "leanne@example.com",
            phone = "1234567890",
            website = "hildegard.org",
            city = "Gwenborough",
            companyName = "Romaguera-Crona"
        )
        assertEquals(NetworkResult.Success(expected), result)
        coVerify(exactly = 1) { userApiService.getUsers() }
    }

    @Test
    fun `empty api list returns EMPTY_RESPONSE`() = runTest {
        every { networkChecker.isConnected() } returns true
        coEvery { userApiService.getUsers() } returns emptyList()

        val result = userRepository.getUser()

        assertEquals(NetworkResult.Error(NetworkError.EMPTY_RESPONSE), result)
    }

    @Test
    fun `timeout exception returns TIMEOUT`() = runTest {
        every { networkChecker.isConnected() } returns true
        coEvery { userApiService.getUsers() } throws SocketTimeoutException()

        val result = userRepository.getUser()

        assertEquals(NetworkResult.Error(NetworkError.TIMEOUT), result)
    }

    @Test
    fun `server error returns SERVER_ERROR`() = runTest {
        every { networkChecker.isConnected() } returns true
        val httpException = HttpException(
            Response.error<List<UserDto>>(500, "".toResponseBody())
        )
        coEvery { userApiService.getUsers() } throws httpException

        val result = userRepository.getUser()

        assertEquals(NetworkResult.Error(NetworkError.SERVER_ERROR), result)
    }
}
