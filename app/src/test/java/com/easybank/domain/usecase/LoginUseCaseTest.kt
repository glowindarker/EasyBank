package com.easybank.domain.usecase

import com.easybank.domain.model.LoginError
import com.easybank.domain.model.LoginResult
import com.easybank.domain.repository.LoginRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LoginUseCaseTest {

    private lateinit var loginRepository: LoginRepository
    private lateinit var loginUseCase: LoginUseCase

    @Before
    fun setUp() {
        loginRepository = mockk()
        loginUseCase = LoginUseCase(loginRepository)
    }

    @Test
    fun `empty username returns EMPTY_USERNAME and does not call repository`() {
        val result = loginUseCase(username = "", password = "Password123")

        assertEquals(LoginResult.Error(LoginError.EMPTY_USERNAME), result)
        verify(exactly = 0) { loginRepository.login(any(), any()) }
    }


    @Test
    fun `empty password returns EMPTY_PASSWORD and does not call repository`() {
        val result = loginUseCase(username = "testuser", password = "")

        assertEquals(LoginResult.Error(LoginError.EMPTY_PASSWORD), result)
        verify(exactly = 0) { loginRepository.login(any(), any()) }
    }

    @Test
    fun `valid credentials return Success and trim username`() {
        every { loginRepository.login("testuser", "Password123") } returns LoginResult.Success

        val result = loginUseCase(username = "  testuser  ", password = "Password123")

        assertEquals(LoginResult.Success, result)
        verify(exactly = 1) { loginRepository.login("testuser", "Password123") }
    }

    @Test
    fun `invalid credentials return INVALID_CREDENTIALS`() {
        val expected = LoginResult.Error(LoginError.INVALID_CREDENTIALS)
        every { loginRepository.login("testuser", "wrong") } returns expected

        val result = loginUseCase(username = "testuser", password = "wrong")

        assertEquals(expected, result)
        verify(exactly = 1) { loginRepository.login("testuser", "wrong") }
    }
}
