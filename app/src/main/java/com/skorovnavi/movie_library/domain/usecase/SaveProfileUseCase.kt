package com.skorovnavi.movie_library.domain.usecase

import com.skorovnavi.movie_library.data.remote.UserProfile
import com.skorovnavi.movie_library.domain.repository.ProfileRepository

class SaveProfileUseCase(private val repo: ProfileRepository) {
    suspend operator fun invoke(profile: UserProfile) = repo.saveProfile(profile)
}