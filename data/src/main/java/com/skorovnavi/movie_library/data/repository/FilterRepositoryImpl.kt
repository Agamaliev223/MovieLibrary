package com.skorovnavi.movie_library.data.repository

import com.skorovnavi.movie_library.data.cache.FilterPreferencesDataStore
import com.skorovnavi.movie_library.domain.model.Filters
import com.skorovnavi.movie_library.domain.repository.FilterRepository
import kotlinx.coroutines.flow.Flow

class FilterRepositoryImpl(private val dataStore: FilterPreferencesDataStore) : FilterRepository {
    override fun observeFilters(): Flow<Filters> = dataStore.observeFilters()
    override suspend fun saveFilters(filters: Filters) = dataStore.saveFilters(filters)
    override suspend fun clear() = dataStore.clear()
}