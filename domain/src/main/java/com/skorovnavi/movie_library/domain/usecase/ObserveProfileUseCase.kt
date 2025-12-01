package com.skorovnavi.movie_library.domain.usecase

import com.skorovnavi.movie_library.domain.model.UserProfile
import com.skorovnavi.movie_library.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow

class ObserveProfileUseCase(private val repo: ProfileRepository) {
    operator fun invoke(): Flow<UserProfile> = repo.observeProfile()
}