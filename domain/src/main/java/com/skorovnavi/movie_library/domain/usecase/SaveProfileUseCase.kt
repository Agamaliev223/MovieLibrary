package com.skorovnavi.movie_library.domain.usecase

import com.skorovnavi.movie_library.domain.model.UserProfile
import com.skorovnavi.movie_library.domain.repository.AlarmPlanner
import com.skorovnavi.movie_library.domain.repository.ProfileRepository

class SaveProfileUseCase(
    private val repo: ProfileRepository,
    private val alarmPlanner: AlarmPlanner,
) {
    suspend operator fun invoke(profile: UserProfile) {
        repo.saveProfile(profile)

        if (profile.notificationTime.isNotBlank()) { alarmPlanner.setReminder(profile) }
    }
}