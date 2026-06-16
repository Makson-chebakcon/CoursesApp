package com.example.favourite.di

import androidx.lifecycle.ViewModel
import com.example.domain.vm.ViewModelKey
import com.example.favourite.FavouriteFragment
import com.example.favourite.vm.FavouriteViewModel
import dagger.Binds
import dagger.Module
import dagger.android.ContributesAndroidInjector
import dagger.multibindings.IntoMap


@Module
abstract class FavouriteModule {

    @ContributesAndroidInjector
    abstract fun favouriteFragment(): FavouriteFragment

    @Binds
    @IntoMap
    @ViewModelKey(FavouriteViewModel::class)
    abstract fun bindFavouriteViewModel(vm: FavouriteViewModel): ViewModel
}