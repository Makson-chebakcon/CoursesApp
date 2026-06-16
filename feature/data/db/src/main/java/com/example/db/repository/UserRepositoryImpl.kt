package com.example.db.repository

import com.example.db.dao.UserDao
import com.example.db.mapper.toDomain
import com.example.db.mapper.toEntity
import com.example.domain.entity.User
import com.example.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
): UserRepository {

    override suspend fun register(user: User):User {
        userDao.insert(user=user.toEntity())
        return user
    }

    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)?.toDomain()
    }

}