package com.skorovnavi.movie_library.domain.model

data class Filters(
    val year: Int? = null,
    val genre: Genre? = null,
    val country: Country? = null,
)