package com.example.favourite.state

import com.example.domain.entity.Course

data class FavouriteState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val selectedIndex: Int = 1,//toolbar
)