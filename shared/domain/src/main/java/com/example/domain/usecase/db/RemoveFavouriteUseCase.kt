package com.example.domain.usecase.db

import com.example.domain.entity.Course
import com.example.domain.repository.FavouriteRepository
import javax.inject.Inject

class RemoveFavouriteUseCase @Inject constructor(
    private val repository: FavouriteRepository
) {

    suspend operator fun invoke(
        course: Course
    ) {
        repository.remove(course)
    }
}