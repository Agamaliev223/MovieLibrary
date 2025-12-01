package com.skrovnavi.movie_library.ui_kit.common

import com.skorovnavi.movie_library.domain.model.Movie

data class MovieListUiState(
    val movies: List<Movie> = emptyList(),
    val filters: Map<String, String> = emptyMap(),
    val searchQuery: String? = null,
    val currentPage: Int = 1,
    val isLoading: Boolean = false,
    val isLoadingNextPage: Boolean = false,
    val error: String? = null,
) {
    val showEmptyState: Boolean
        get() = movies.isEmpty() && !isLoading && error == null

    val showLoading: Boolean
        get() = isLoading && movies.isEmpty()

    val showContent: Boolean
        get() = movies.isNotEmpty() && !isLoading && error == null

    val showError: Boolean
        get() = error != null && movies.isEmpty()

    val haveFilters: Boolean
        get() = filters.isNotEmpty()
}