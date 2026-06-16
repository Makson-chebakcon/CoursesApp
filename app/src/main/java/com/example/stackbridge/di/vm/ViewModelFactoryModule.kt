package com.example.stackbridge.di.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import dagger.Module
import dagger.Provides
import javax.inject.Provider

@Module
class ViewModelFactoryModule {

    @Provides
    fun provideFactory(
        creators: Map<Class<out ViewModel>, @JvmSuppressWildcards Provider<ViewModel>>
    ): ViewModelProvider.Factory {
        return object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val creator = creators[modelClass]
                    ?: creators.entries.firstOrNull {
                        modelClass.isAssignableFrom(it.key)
                    }?.value
                    ?: throw IllegalArgumentException("Unknown ViewModel $modelClass")

                return creator.get() as T
            }
        }
    }
}