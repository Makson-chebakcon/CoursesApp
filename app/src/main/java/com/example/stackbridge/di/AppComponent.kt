package com.example.stackbridge.di

import android.app.Application
import com.example.db.di.DatabaseModule
import com.example.auth.di.AuthModule
import com.example.favourite.di.FavouriteModule
import com.example.mainscreen.di.MainModule
import com.example.network.di.NetworkModule
import com.example.profile.di.ProfileModule
import com.example.stackbridge.App
import com.example.stackbridge.di.navigate.NavigationModule
import com.example.stackbridge.di.vm.ViewModelFactoryModule
import dagger.BindsInstance
import dagger.Component
import dagger.android.AndroidInjectionModule
import dagger.android.AndroidInjector
import dagger.android.support.AndroidSupportInjectionModule
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AndroidInjectionModule::class,
        AndroidSupportInjectionModule::class,
        ActivityModule::class,
        AuthModule::class,
        DatabaseModule::class,
        MainModule::class,
        NetworkModule::class,
        ViewModelFactoryModule::class,
        NavigationModule::class,
        FavouriteModule::class,
        ProfileModule::class
    ]
)
interface AppComponent: AndroidInjector<App> {

    @Component.Factory
    interface Factory {
        fun create(@BindsInstance app: Application): AppComponent
    }
}