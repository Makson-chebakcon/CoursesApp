package com.example.auth

sealed interface AuthEffect {
    data class OpenUrl(val url: String) : AuthEffect
    data object NavigateToMain : AuthEffect
}