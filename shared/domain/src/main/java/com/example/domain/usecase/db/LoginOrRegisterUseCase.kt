package com.example.domain.usecase.db

import com.example.domain.entity.User
import com.example.domain.repository.UserRepository
import javax.inject.Inject

class LoginOrRegisterUseCase @Inject constructor(
    private val userRepository: UserRepository
) {

    suspend operator fun invoke(email: String, password: String): User? {

        val user = userRepository.getUserByEmail(email)

        return if (user == null) {
            val newUser = User(
                id = 0,
                email = email,
                password = password
            )

            userRepository.register(newUser)
        } else {

            if (user.password != password) {
                return null
            }

            user
        }
    }
}