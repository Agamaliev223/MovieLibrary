package com.skorovnavi.movie_library.domain.repository

import com.skorovnavi.movie_library.domain.model.Filters
import kotlinx.coroutines.flow.Flow

interface FilterRepository {
    fun observeFilters(): Flow<Filters>
    suspend fun saveFilters(filters: Filters)
    suspend fun clear()
}