package com.skorovnavi.movie_library.data.cache

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.skorovnavi.movie_library.data.mappers.toDomain
import com.skorovnavi.movie_library.data.remote.CountryDto
import com.skorovnavi.movie_library.data.remote.GenreDto
import com.skorovnavi.movie_library.domain.model.Filters
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATASTORE_NAME = "filter_prefs"

val Context.filterDataStore by preferencesDataStore(name = DATASTORE_NAME)

object FilterKeys {
    val YEAR = intPreferencesKey("year")
    val GENRE = stringPreferencesKey("genre")
    val COUNTRY = stringPreferencesKey("country")
}

class FilterPreferencesDataStore(private val context: Context) {
    fun observeFilters(): Flow<Filters> {
        return context.filterDataStore.data.map { prefs ->
            Filters(
                year = prefs[FilterKeys.YEAR],
                genre = prefs[FilterKeys.GENRE]?.let { name ->
                    GenreDto(name).toDomain()
                },
                country = prefs[FilterKeys.COUNTRY]?.let { name ->
                    CountryDto(name).toDomain()
                }
            )
        }
    }

    suspend fun saveFilters(filters: Filters) {
        context.filterDataStore.edit { prefs ->

            val year = filters.year
            if (year != null) prefs[FilterKeys.YEAR] = year
            else prefs.remove(FilterKeys.YEAR)

            val genre = filters.genre
            if (genre != null) prefs[FilterKeys.GENRE] = genre.name
            else prefs.remove(FilterKeys.GENRE)

            val country = filters.country
            if (country != null) prefs[FilterKeys.COUNTRY] = country.name
            else prefs.remove(FilterKeys.COUNTRY)
        }
    }

    suspend fun clear() {
        context.filterDataStore.edit { it.clear() }
    }
}