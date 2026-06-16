package com.example.auth.event

sealed interface AuthActionEvent {
    data object LoginClicked : AuthActionEvent
    data object VkClicked : AuthActionEvent
    data object OkClicked : AuthActionEvent
}