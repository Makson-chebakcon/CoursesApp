package com.example.network.dto

import com.google.gson.annotations.SerializedName

data class CourseDto(
    val id: Int,
    val title: String,
    @SerializedName("text")
    val description: String,
    val price: String,
    @SerializedName("rate")
    val rating: String,
    val startDate: String,
    @SerializedName("hasLike")
    val isLiked: Boolean,
    val publishDate: String
)
