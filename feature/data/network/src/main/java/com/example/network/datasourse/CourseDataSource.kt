package com.example.network.datasourse

import com.example.network.api.CourseApi
import com.example.network.dto.CoursesResponseDto
import javax.inject.Inject

class CourseRemoteDataSource @Inject constructor(
    private val api: CourseApi
) {

    suspend fun getCourses(): CoursesResponseDto {
        return api.getCourses()
    }
}