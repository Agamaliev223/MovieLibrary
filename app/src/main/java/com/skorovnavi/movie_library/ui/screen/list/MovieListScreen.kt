package com.skorovnavi.movie_library.ui.screen.list

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.skorovnavi.movie_library.di.AppViewModelProvider
import com.skorovnavi.movie_library.ui.common.MovieListContent

@Composable
fun MovieListScreen(
    onMovieClick: (Long) -> Unit,
    onFiltersClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MovieListViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val state by viewModel.uiState.collectAsState()
    val showPermissionDialog by viewModel.showPermissionPopup.collectAsState()

    val requestPermissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                viewModel.onPermissionGranted()
            } else {
                viewModel.onSkipPermission()
            }
        }

    if (showPermissionDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.onSkipPermission() },
            title = { Text("Разрешить уведомления") },
            text = { Text("Хочешь получать уведомления о выходе новых фильмов?") },
            confirmButton = {
                Text(
                    text = "Разрешить",
                    modifier = Modifier
                        .clickable {
                            requestPermissionLauncher.launch(
                                Manifest.permission.POST_NOTIFICATIONS
                            )
                        }
                        .padding(12.dp)
                )
            },
            dismissButton = {
                Text(
                    text = "Пропустить",
                    modifier = Modifier
                        .clickable { viewModel.onSkipPermission() }
                        .padding(12.dp)
                )
            }
        )
    }


    LaunchedEffect(state.error) {
        if (state.error != null) {
            viewModel.clearError()
        }
    }

    MovieListContent(
        state = state,
        onSearchChange = { query -> viewModel.searchMovies(query) },
        onFiltersClick = onFiltersClick,
        onRetryPageLoad = { viewModel.searchMovies(state.searchQuery ?: "") },
        onLoadNextPage = { viewModel.loadNextPage() },
        onMovieClick = { id -> onMovieClick(id) },
        onToggleFavorite = { id -> viewModel.changeFavorites(id) },
        modifier = modifier,
    )
}