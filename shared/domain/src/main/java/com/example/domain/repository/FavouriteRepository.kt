package com.example.domain.repository

import com.example.domain.entity.Course

interface FavouriteRepository {

    suspend fun save(course: Course)

    suspend fun remove(course: Course)

    suspend fun getAll(): List<Course>
}