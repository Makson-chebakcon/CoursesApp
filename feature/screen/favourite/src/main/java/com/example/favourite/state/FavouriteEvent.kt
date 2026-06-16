package com.example.favourite.state

sealed class FavouriteEvent {

    data class BottomNavClicked(val index: Int) : FavouriteEvent()

    data class FavouriteClicked(val id: Int) : FavouriteEvent()

    object Load : FavouriteEvent()
}