package com.skorovnavi.movie_library.domain.repository

import com.skorovnavi.movie_library.domain.model.UserProfile

interface AlarmPlanner {
    fun setReminder(profile: UserProfile)
}