package com.skorovnavi.movie_library.domain.usecase

import com.skorovnavi.movie_library.domain.repository.NotificationPopupRepository

class MarkNotificationPopupShownUseCase(
    private val repo: NotificationPopupRepository,
) {
    suspend operator fun invoke() = repo.markPopupAsShown()
}