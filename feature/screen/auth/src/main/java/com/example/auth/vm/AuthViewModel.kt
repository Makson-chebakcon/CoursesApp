package com.example.auth.vm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.AuthEffect
import com.example.auth.event.AuthActionEvent
import com.example.auth.event.AuthInputEvent
import com.example.auth.state.AuthUiState
import com.example.domain.usecase.db.LoginOrRegisterUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class AuthViewModel @Inject constructor(
    private val loginOrRegisterUseCase: LoginOrRegisterUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(AuthUiState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<AuthEffect>()
    val effect = _effect.asSharedFlow()

    fun onInput(event: AuthInputEvent) {
        when (event) {
            is AuthInputEvent.EmailChanged -> {
                _state.value = _state.value.copy(
                    email = event.email,
                )
            }

            is AuthInputEvent.PasswordChanged -> {
                _state.value = _state.value.copy(
                    password = event.password,
                )
            }
        }
    }

    fun onAction(event: AuthActionEvent) {
        when (event) {

            AuthActionEvent.LoginClicked -> {
                login()
            }

            AuthActionEvent.VkClicked -> {
                openVk()
            }

            AuthActionEvent.OkClicked -> {
                openOk()
            }
        }
    }

    private fun login() {
        viewModelScope.launch {

            val current = _state.value

            _state.value = current.copy(
                isLoading = true,
            )

            if (current.email.isBlank() || current.password.isBlank()) {
                _state.value = current.copy(
                    isLoading = false,
                )
                return@launch
            }

            val result = loginOrRegisterUseCase(
                email = current.email,
                password = current.password
            )

            _state.value = current.copy(
                isLoading = false
            )

            if (result == null) {
                _state.value = current.copy(
                    isLoading = false,
                )
                return@launch
            }
            _effect.emit(AuthEffect.NavigateToMain)
        }
    }

    private fun openVk() {
        viewModelScope.launch {
            _effect.emit(
                AuthEffect.OpenUrl("https://vk.com")
            )
        }
    }

    private fun openOk() {
        viewModelScope.launch {
            _effect.emit(
                AuthEffect.OpenUrl("https://ok.ru")
            )
        }
    }

}