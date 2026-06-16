package com.example.db.mapper

import com.example.db.entity.CourseEntity
import com.example.db.entity.UserEntity
import com.example.domain.entity.Course
import com.example.domain.entity.User

fun UserEntity.toDomain(): User {
    return User(
        id = id,
        email = email,
        password = password
    )
}
fun User.toEntity(): UserEntity {
    return UserEntity(
        email = email,
        password = password
    )
}
fun CourseEntity.toDomain(): Course{
    return Course(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate
    )
}

fun  Course.toEntity(): CourseEntity {
    return CourseEntity(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate
    )
}