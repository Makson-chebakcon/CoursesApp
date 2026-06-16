package com.example.mainscreen.di

import androidx.lifecycle.ViewModel
import com.example.domain.vm.ViewModelKey
import com.example.mainscreen.MainFragment
import com.example.mainscreen.vm.MainViewModel
import dagger.Binds
import dagger.Module
import dagger.android.ContributesAndroidInjector
import dagger.multibindings.IntoMap

@Module
abstract class MainModule {

    @ContributesAndroidInjector
    abstract fun mainFragment(): MainFragment

    @Binds
    @IntoMap
    @ViewModelKey(MainViewModel::class)
    abstract fun bindMainViewModel(vm: MainViewModel): ViewModel
    
}