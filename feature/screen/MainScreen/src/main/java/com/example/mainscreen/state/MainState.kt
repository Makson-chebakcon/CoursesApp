package com.example.mainscreen.state

import com.example.domain.entity.Course

data class MainState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val query: String = "",
    val selectedIndex: Int = 0,//toolbar
    val sortNewestFirst: Boolean = false
)