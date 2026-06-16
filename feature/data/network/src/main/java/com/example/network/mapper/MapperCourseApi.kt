package com.example.network.mapper

import com.example.domain.entity.Course
import com.example.network.dto.CourseDto
import com.example.network.model.CourseModel

fun CourseDto.toModel() = CourseModel(
    id = id,
    title = title,
    text = description,
    price = price,
    rate = rating,
    startDate = startDate,
    hasLike = isLiked,
    publishDate = publishDate
)

fun CourseDto.toEntity() = Course(
    id = id,
    title = title,
    text = description,
    price = price,
    rate = rating,
    startDate = startDate,
    hasLike = isLiked,
    publishDate = publishDate
)