package com.example.auth.di

import androidx.lifecycle.ViewModel
import com.example.auth.AuthFragment
import com.example.auth.vm.AuthViewModel
import com.example.domain.vm.ViewModelKey
import dagger.Binds
import dagger.Module
import dagger.android.ContributesAndroidInjector
import dagger.multibindings.IntoMap

@Module
abstract class AuthModule {

    @ContributesAndroidInjector
    abstract fun authFragment(): AuthFragment

    @Binds
    @IntoMap
    @ViewModelKey(AuthViewModel::class)
    abstract fun bindAuthViewModel(
        vm: AuthViewModel
    ): ViewModel

}