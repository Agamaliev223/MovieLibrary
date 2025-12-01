package com.skorovnavi.movie_library.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.skorovnavi.movie_library.di.AppViewModelProvider
import com.skorovnavi.movie_library.presentation.screen.detail.MovieDetailScreen
import com.skorovnavi.movie_library.presentation.screen.favorites.FavoritesListScreen
import com.skorovnavi.movie_library.presentation.screen.filters.FiltersScreen
import com.skorovnavi.movie_library.presentation.screen.list.MovieListScreen
import com.skorovnavi.movie_library.presentation.screen.profile.ProfileEditScreen
import com.skorovnavi.movie_library.presentation.screen.profile.ProfileScreen

@Composable
fun MovieAppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            MovieBottomNavigationBar(navController = navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Movies.route,
            modifier = modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Movies.route) {
                MovieListScreen(
                    onMovieClick = { movieId ->
                        navController.navigate(Routes.createMovieDetailRoute(movieId))
                    },
                    onFiltersClick = { navController.navigate(Routes.MOVIE_FILTERS) },
                    modifier = modifier,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }

            composable(BottomNavItem.Favorites.route) {
                FavoritesListScreen(
                    onMovieClick = { movieId ->
                        navController.navigate(Routes.createMovieDetailRoute(movieId))
                    },
                    onFiltersClick = { navController.navigate(Routes.MOVIE_FILTERS) },
                    modifier = modifier,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }

            composable(
                route = Routes.MOVIE_DETAIL,
                arguments = listOf(
                    navArgument("movieId") {
                        type = NavType.LongType
                        defaultValue = 0L
                    }
                )
            ) { backStackEntry ->
                val movieId = backStackEntry.arguments?.getLong("movieId") ?: 0L
                MovieDetailScreen(
                    movieId = movieId,
                    modifier = modifier,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }

            composable(Routes.MOVIE_FILTERS) {
                FiltersScreen(
                    onDone = { navController.popBackStack() },
                    modifier = modifier,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }

            composable(BottomNavItem.Profile.route) {
                ProfileScreen(
                    onEditClick = { navController.navigate(Routes.PROFILE_EDIT) },
                    modifier = modifier,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }

            composable(Routes.PROFILE_EDIT) {
                ProfileEditScreen(
                    onBack = { navController.popBackStack() },
                    modifier = modifier,
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }
        }
    }
}
