package com.example.profile.di

import com.example.profile.ProfileFragment
import dagger.Module
import dagger.android.ContributesAndroidInjector


@Module
abstract class ProfileModule {
    @ContributesAndroidInjector
    abstract fun profileFragment(): ProfileFragment
}