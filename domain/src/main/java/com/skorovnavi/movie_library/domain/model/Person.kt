package com.skorovnavi.movie_library.domain.model

data class Person(
    val id: Int,
    val name: String,
    val photo: String,
    val sex: Sex,
    val profession: String?
)

enum class Sex {
    MALE, FEMALE
}