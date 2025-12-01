package com.skorovnavi.movie_library.data.cache

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.skorovnavi.movie_library.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.profileDataStore by preferencesDataStore("user_profile")

class ProfilePreferencesDataStore(private val context: Context) {

    companion object {
        private val KEY_NAME = stringPreferencesKey("name")
        private val KEY_POSITION = stringPreferencesKey("position")
        private val KEY_PHOTO_URI = stringPreferencesKey("photo_uri")
        private val KEY_RESUME_URL = stringPreferencesKey("resume_url")
        private val KEY_NOTIFICATION_TIME = stringPreferencesKey("favorite_time")
    }

    val profileFlow: Flow<UserProfile> = context.profileDataStore.data.map { prefs ->
        UserProfile(
            name = prefs[KEY_NAME] ?: "",
            position = prefs[KEY_POSITION] ?: "",
            photoUri = prefs[KEY_PHOTO_URI] ?: "",
            resumeUrl = prefs[KEY_RESUME_URL] ?: "",
            notificationTime = prefs[KEY_NOTIFICATION_TIME] ?: "",
        )
    }

    suspend fun saveProfile(profile: UserProfile) {
        context.profileDataStore.edit { prefs ->
            prefs[KEY_NAME] = profile.name
            prefs[KEY_POSITION] = profile.position
            prefs[KEY_PHOTO_URI] = profile.photoUri
            prefs[KEY_RESUME_URL] = profile.resumeUrl
            prefs[KEY_NOTIFICATION_TIME] = profile.notificationTime
        }
    }
}