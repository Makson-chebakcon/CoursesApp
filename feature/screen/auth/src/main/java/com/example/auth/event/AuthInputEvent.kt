package com.example.auth.event

sealed interface AuthInputEvent {
    data class EmailChanged(val email: String) : AuthInputEvent
    data class PasswordChanged(val password: String) : AuthInputEvent
}