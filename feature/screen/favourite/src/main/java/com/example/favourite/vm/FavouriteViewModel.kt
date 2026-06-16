package com.example.favourite.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.db.AddFavouriteUseCase
import com.example.domain.usecase.db.GetFavouriteCoursesUseCase
import com.example.domain.usecase.db.RemoveFavouriteUseCase
import com.example.favourite.state.FavouriteEvent
import com.example.favourite.state.FavouriteState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class FavouriteViewModel @Inject constructor(
    private val addFavouriteUseCase: AddFavouriteUseCase,
    private val removeFavouriteUseCase: RemoveFavouriteUseCase,
    private val getFavouriteUseCase: GetFavouriteCoursesUseCase,
) : ViewModel()  {

    private val _state = MutableStateFlow(FavouriteState())
    val state: StateFlow<FavouriteState> = _state

    init {
        onEvent(FavouriteEvent.Load)
    }


    fun onEvent(event: FavouriteEvent) {
        when (event) {

            is FavouriteEvent.Load -> load()

            is FavouriteEvent.BottomNavClicked -> {
                _state.value = _state.value.copy(selectedIndex = event.index)//toolbar
            }

            is FavouriteEvent.FavouriteClicked -> {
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

                        _state.value = _state.value.copy(
                            courses = _state.value.courses.map {
                                if (it.id == event.id) {
                                    updatedCourse
                                } else {
                                    it
                                }
                            }
                        )

                    } else {
                        removeFavouriteUseCase(updatedCourse)

                        _state.value = _state.value.copy(
                            courses = _state.value.courses.filter {
                                it.id != event.id
                            }
                        )
                    }

                }
            }

        }
    }
    private fun load() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)

            try {
                val favouriteCourses = getFavouriteUseCase()

                _state.value = _state.value.copy(
                    isLoading = false,
                    courses = favouriteCourses
                )
            } catch (e: Exception) {

                _state.value = _state.value.copy(
                    isLoading = false,
                    courses = emptyList()
                )

            }

        }
    }

}