package com.example.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.db.dao.CourseDao
import com.example.db.dao.UserDao
import com.example.db.entity.CourseEntity
import com.example.db.entity.UserEntity

@Database(
    entities = [CourseEntity::class, UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun courseDao(): CourseDao
    abstract fun userDao(): UserDao
}