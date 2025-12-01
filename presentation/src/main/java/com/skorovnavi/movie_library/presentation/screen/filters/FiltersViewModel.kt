package com.skorovnavi.movie_library.presentation.screen.filters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skorovnavi.movie_library.domain.model.Country
import com.skorovnavi.movie_library.domain.model.Filters
import com.skorovnavi.movie_library.domain.model.Genre
import com.skorovnavi.movie_library.domain.repository.FilterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FiltersViewModel(private val filterRepo: FilterRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(FiltersUiState())
    val uiState: StateFlow<FiltersUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            filterRepo.observeFilters().collect { prefs ->
                _uiState.value = FiltersUiState(
                    year = prefs.year,
                    genre = prefs.genre,
                    country = prefs.country,
                )
            }
        }
    }

    fun updateYear(year: String) {
        _uiState.update { it.copy(year = year.toIntOrNull()) }
    }

    fun updateGenre(genre: String) {
        _uiState.update { it.copy(genre = if (genre.isBlank()) null else Genre(name = genre)) }
    }

    fun updateCountry(country: String) {
        _uiState.update { it.copy(country = if (country.isBlank()) null else Country(name = country)) }
    }

    fun clearAll() {
        _uiState.update { FiltersUiState() }
        viewModelScope.launch { filterRepo.clear() }
    }

    fun saveFilters() {
        viewModelScope.launch {
            val state = _uiState.value
            filterRepo.saveFilters(
                Filters(
                    year = state.year,
                    genre = state.genre,
                    country = state.country,
                )

            )
        }
    }
}

data class FiltersUiState(
    val year: Int? = null,
    val genre: Genre? = null,
    val country: Country? = null,
)