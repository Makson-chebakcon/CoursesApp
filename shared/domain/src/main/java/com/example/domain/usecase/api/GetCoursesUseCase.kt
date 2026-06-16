package com.example.domain.usecase.api

import com.example.domain.entity.Course
import com.example.domain.repository.CourseApiRepository
import javax.inject.Inject

class GetCoursesUseCase @Inject constructor(
    private val repository: CourseApiRepository
) {

    suspend operator fun invoke(): List<Course> {
        return repository.getCourses()
    }
}