package com.skorovnavi.movie_library.data.repository

import com.skorovnavi.movie_library.data.cache.ProfilePreferencesDataStore
import com.skorovnavi.movie_library.domain.model.UserProfile
import com.skorovnavi.movie_library.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow

class ProfileRepositoryImpl(private val dataStore: ProfilePreferencesDataStore) : ProfileRepository {
    override fun observeProfile(): Flow<UserProfile> = dataStore.profileFlow
    override suspend fun saveProfile(profile: UserProfile) = dataStore.saveProfile(profile)
}