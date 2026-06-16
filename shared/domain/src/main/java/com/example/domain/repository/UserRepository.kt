package com.example.domain.repository

import com.example.domain.entity.User

interface UserRepository {
    suspend fun register(user: User): User
    suspend fun getUserByEmail(email: String): User?

}