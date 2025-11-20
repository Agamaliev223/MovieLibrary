package com.skorovnavi.movie_library.domain.usecase

import com.skorovnavi.movie_library.data.remote.UserProfile
import com.skorovnavi.movie_library.domain.repository.ProfileRepository
import com.skorovnavi.movie_library.managers.AlarmPlanner

class SaveProfileUseCase(
    private val repo: ProfileRepository,
    private val alarmPlanner: AlarmPlanner,
) {
    suspend operator fun invoke(profile: UserProfile) {
        repo.saveProfile(profile)

        if (profile.notificationTime.isNotBlank()) { alarmPlanner.setReminder(profile) }
    }
}