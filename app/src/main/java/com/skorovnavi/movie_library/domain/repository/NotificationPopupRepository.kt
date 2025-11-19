package com.skorovnavi.movie_library.domain.repository

import kotlinx.coroutines.flow.Flow

interface NotificationPopupRepository {
    fun observePopupShown(): Flow<Boolean>
    suspend fun markPopupAsShown()
}