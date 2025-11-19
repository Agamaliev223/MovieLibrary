package com.skorovnavi.movie_library.data.remote

data class UserProfile(
    val name: String,
    val position: String,
    val photoUri: String,
    val resumeUrl: String,
    val notificationTime: String,
)