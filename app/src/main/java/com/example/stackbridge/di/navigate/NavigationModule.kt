package com.example.stackbridge.di.navigate

import com.example.auth.navigate.AuthNavigator
import com.example.favourite.navigate.FavouriteNavigateToolBar
import com.example.mainscreen.navigate.MainNavigateToolBar
import com.example.profile.navigate.ProfileNavigateToolBar
import com.example.stackbridge.navigate.AuthNavigatorImpl
import com.example.stackbridge.navigate.NavigateToolBarImpl
import dagger.Module
import dagger.Provides

@Module
class NavigationModule {

    @Provides
    fun provideAuthNavigator(
        impl: AuthNavigatorImpl
    ): AuthNavigator = impl

    @Provides
    fun provideFavouriteNavigateToolBar(
        impl: NavigateToolBarImpl
    ): FavouriteNavigateToolBar = impl


    @Provides
    fun provideMainNavigateToolBar(
        impl: NavigateToolBarImpl
    ): MainNavigateToolBar = impl

    @Provides
    fun provideProfileNavigateToolBar(
        impl: NavigateToolBarImpl
    ): ProfileNavigateToolBar = impl

}