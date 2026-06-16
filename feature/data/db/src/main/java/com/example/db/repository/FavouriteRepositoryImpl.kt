package com.example.db.repository

import com.example.db.dao.CourseDao
import com.example.db.mapper.toDomain
import com.example.db.mapper.toEntity
import com.example.domain.entity.Course
import com.example.domain.repository.FavouriteRepository
import javax.inject.Inject

class FavouriteRepositoryImpl @Inject constructor(
    private val dao: CourseDao
) : FavouriteRepository {
    override suspend fun save(course: Course) {
        dao.insert(course.toEntity())
    }

    override suspend fun remove(course: Course) {
        dao.delete(course.toEntity())
    }

    override suspend fun getAll(): List<Course> {
        return dao.getAllFavorites().map { it.toDomain() }
    }
}