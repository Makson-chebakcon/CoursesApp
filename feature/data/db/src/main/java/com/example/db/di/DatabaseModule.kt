package com.example.db.di

import android.app.Application
import androidx.room.Room
import com.example.db.AppDatabase
import com.example.db.dao.CourseDao
import com.example.db.dao.UserDao
import com.example.db.repository.FavouriteRepositoryImpl
import com.example.db.repository.UserRepositoryImpl
import com.example.domain.repository.FavouriteRepository
import com.example.domain.repository.UserRepository
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(context: Application): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "app_db"
        ).build()
    }


    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

    @Provides
    fun provideCourseDao(db: AppDatabase): CourseDao = db.courseDao()

    @Provides
    fun provideUserRepository(
        impl: UserRepositoryImpl
    ): UserRepository = impl

    @Provides
    fun provideFavouriteRepository(
        impl: FavouriteRepositoryImpl
    ): FavouriteRepository = impl

}