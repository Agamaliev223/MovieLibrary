package com.skorovnavi.movie_library.domain.usecase

import com.skorovnavi.movie_library.data.cache.NotificationPreferencesDataStore
import com.skorovnavi.movie_library.domain.repository.NotificationPopupRepository
import kotlinx.coroutines.flow.Flow

class ShouldShowNotificationPopupUseCase(
    private val repo: NotificationPopupRepository,
) {
    operator fun invoke(): Flow<Boolean> = repo.observePopupShown()
}