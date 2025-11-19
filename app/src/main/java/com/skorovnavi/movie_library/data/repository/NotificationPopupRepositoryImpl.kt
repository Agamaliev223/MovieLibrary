package com.skorovnavi.movie_library.data.repository

import com.skorovnavi.movie_library.data.cache.NotificationPreferencesDataStore
import com.skorovnavi.movie_library.domain.repository.NotificationPopupRepository
import kotlinx.coroutines.flow.Flow

class NotificationPopupRepositoryImpl(
    private val prefs: NotificationPreferencesDataStore,
) : NotificationPopupRepository {

    override fun observePopupShown(): Flow<Boolean> {
        return prefs.wasPopupShown
    }

    override suspend fun markPopupAsShown() {
        prefs.setPopupShown()
    }
}