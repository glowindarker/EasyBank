package com.easybank.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.easybank.domain.repository.SessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val sessionRepository: SessionRepository
) : ViewModel() {

    private val _initialIsLoggedIn = MutableStateFlow<Boolean?>(null)
    val initialIsLoggedIn: StateFlow<Boolean?> = _initialIsLoggedIn.asStateFlow()

    init {
        viewModelScope.launch {
            _initialIsLoggedIn.value = sessionRepository.isLoggedIn.first()
        }
    }

    fun logout() {
        viewModelScope.launch {
            sessionRepository.setLoggedIn(false)
        }
    }
}
