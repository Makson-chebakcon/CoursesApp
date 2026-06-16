package com.example.mainscreen.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.api.GetCoursesUseCase
import com.example.domain.usecase.db.AddFavouriteUseCase
import com.example.domain.usecase.db.GetFavouriteCoursesUseCase
import com.example.domain.usecase.db.RemoveFavouriteUseCase
import com.example.mainscreen.state.MainEvent
import com.example.mainscreen.state.MainState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel @Inject constructor(
    private val getCoursesUseCase: GetCoursesUseCase,
    private val addFavouriteUseCase: AddFavouriteUseCase,
    private val removeFavouriteUseCase: RemoveFavouriteUseCase,
    private val getFavouriteUseCase: GetFavouriteCoursesUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state

    init {
        onEvent(MainEvent.Load)
    }

    fun onEvent(event: MainEvent) {
        when (event) {

            MainEvent.Load -> load()

            is MainEvent.QueryChanged -> {
                _state.value = _state.value.copy(query = event.query)
            }

            is MainEvent.BottomNavClicked -> {
                _state.value = _state.value.copy(selectedIndex = event.index)//toolbar
            }

            is MainEvent.FavouriteClicked -> {
                viewModelScope.launch {

                    val course = _state.value.courses
                        .find { it.id == event.id }
                        ?: return@launch

                    val updatedCourse = course.copy(
                        hasLike = !course.hasLike
                    )

                    if (updatedCourse.hasLike) {

                        addFavouriteUseCase(
                            updatedCourse
                        )

                    } else {
                        removeFavouriteUseCase(
                            updatedCourse
                        )
                    }
                    _state.value = _state.value.copy(
                        courses = _state.value.courses.map {
                            if (it.id == event.id) {
                                updatedCourse
                            } else {
                                it
                            }
                        }
                    )

                }


            }

            is MainEvent.CourseClicked -> {
                //nav to detail course
            }

            is MainEvent.FilterByDateClicked -> {
                toggleDateFilter()
            }

        }
    }

    private fun load() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            try {
                val networkCourses = getCoursesUseCase()

                val favouriteCourses = getFavouriteUseCase()

                val favouriteIds = favouriteCourses
                    .map { it.id }
                    .toSet()

                val mergedCourses = networkCourses.map { course ->

                    if (course.id in favouriteIds) {
                        course.copy(
                            hasLike = true
                        )
                    } else {
                        course.copy(
                            hasLike = false
                        )
                    }

                }
                _state.value = _state.value.copy(
                    isLoading = false,
                    courses = mergedCourses
                )


            } catch (e: Exception) {

                _state.value = _state.value.copy(
                    isLoading = false
                )

            }

        }
    }

    private fun toggleDateFilter() {

        val newSortOrder = !_state.value.sortNewestFirst

        val sortedCourses =
            if (newSortOrder) {
                _state.value.courses.sortedByDescending {
                    it.publishDate
                }
            } else {
                _state.value.courses.sortedBy {
                    it.id
                }
            }

        _state.value = _state.value.copy(
            sortNewestFirst = newSortOrder,
            courses = sortedCourses
        )
    }
}