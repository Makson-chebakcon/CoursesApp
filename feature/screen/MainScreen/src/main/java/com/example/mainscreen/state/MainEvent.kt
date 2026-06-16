package com.example.mainscreen.state

sealed class MainEvent {

    data class QueryChanged(val query: String) : MainEvent()

    data class CourseClicked(val courseId: Int) : MainEvent()

    data class BottomNavClicked(val index: Int) : MainEvent()

    data class FavouriteClicked(val id: Int) : MainEvent()
    object Load : MainEvent()

    data object FilterByDateClicked : MainEvent()


}