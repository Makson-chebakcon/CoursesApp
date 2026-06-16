package com.example.network.repository

import com.example.domain.entity.Course
import com.example.domain.repository.CourseApiRepository
import com.example.network.datasourse.CourseRemoteDataSource
import com.example.network.mapper.toEntity
import javax.inject.Inject

class CourseRepositoryImpl @Inject constructor(
    private val dataSource: CourseRemoteDataSource
) : CourseApiRepository {

    override suspend fun getCourses(): List<Course> {
        return dataSource
            .getCourses()
            .courses
            .map { it.toEntity() }
    }
}