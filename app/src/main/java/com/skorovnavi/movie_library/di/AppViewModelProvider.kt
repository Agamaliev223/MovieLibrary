package com.skorovnavi.movie_library.di

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.skorovnavi.movie_library.MovieLibraryApplication
import com.skorovnavi.movie_library.domain.usecase.GetMovieDetailsUseCase
import com.skorovnavi.movie_library.domain.usecase.GetMovieDetailsWithFallbackUseCase
import com.skorovnavi.movie_library.domain.usecase.GetMoviesUseCase
import com.skorovnavi.movie_library.domain.usecase.MarkNotificationPopupShownUseCase
import com.skorovnavi.movie_library.domain.usecase.ObserveFavoriteIdsUseCase
import com.skorovnavi.movie_library.domain.usecase.ObserveFavoritesUseCase
import com.skorovnavi.movie_library.domain.usecase.ObserveProfileUseCase
import com.skorovnavi.movie_library.domain.usecase.SaveProfileUseCase
import com.skorovnavi.movie_library.domain.usecase.ShouldShowNotificationPopupUseCase
import com.skorovnavi.movie_library.domain.usecase.ToggleFavoriteUseCase
import com.skorovnavi.movie_library.presentation.screen.detail.MovieDetailViewModel
import com.skorovnavi.movie_library.presentation.screen.favorites.FavoritesViewModel
import com.skorovnavi.movie_library.presentation.screen.filters.FiltersViewModel
import com.skorovnavi.movie_library.presentation.screen.list.MovieListViewModel
import com.skorovnavi.movie_library.presentation.screen.profile.ProfileViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {

        initializer {
            MovieListViewModel(
                getMoviesUseCase = GetMoviesUseCase(
                    moviesRepo = movieApplication().container.moviesRepository,
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
                observeFavoriteIdsUseCase = ObserveFavoriteIdsUseCase(
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
                getMovieDetailsUseCase = GetMovieDetailsUseCase(
                    moviesRepo = movieApplication().container.moviesRepository,
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
                toggleFavoriteUseCase = ToggleFavoriteUseCase(
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
                filterRepo = movieApplication().container.filterRepository,
                shouldShowPopupUseCase = ShouldShowNotificationPopupUseCase(
                    repo = movieApplication().container.notificationPopupRepository,
                ),
                markPopupShownUseCase = MarkNotificationPopupShownUseCase(
                    repo = movieApplication().container.notificationPopupRepository,
                ),
            )
        }

        initializer {
            FavoritesViewModel(
                observeFavoritesUseCase = ObserveFavoritesUseCase(
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
                toggleFavoriteUseCase = ToggleFavoriteUseCase(
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
                filterRepo = movieApplication().container.filterRepository,
            )
        }

        initializer {
            MovieDetailViewModel(
                getMovieDetailsWithFallbackUseCase = GetMovieDetailsWithFallbackUseCase(
                    getMovieDetailsUseCase = GetMovieDetailsUseCase(
                        moviesRepo = movieApplication().container.moviesRepository,
                        favoritesRepo = movieApplication().container.favoritesRepository,
                    ),
                    favoritesRepo = movieApplication().container.favoritesRepository,
                ),
            )
        }

        initializer {
            FiltersViewModel(filterRepo = movieApplication().container.filterRepository)
        }

        initializer {
            ProfileViewModel(
                observeProfileUseCase = ObserveProfileUseCase(
                    repo = movieApplication().container.profileRepository
                ),
                saveProfileUseCase = SaveProfileUseCase(
                    repo = movieApplication().container.profileRepository,
                    alarmPlanner = movieApplication().container.alarmPlanner,
                )
            )
        }
    }
}

fun CreationExtras.movieApplication(): MovieLibraryApplication =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as MovieLibraryApplication)