package com.skorovnavi.movie_library.data.cache

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.notificationPrefs by preferencesDataStore("notification_prefs")

class NotificationPreferencesDataStore(private val context: Context) {

    companion object {
        private val KEY_PERMISSION_SHOWN = booleanPreferencesKey("permission_popup_shown")
    }

    val wasPopupShown: Flow<Boolean> =
        context.notificationPrefs.data.map { prefs ->
            prefs[KEY_PERMISSION_SHOWN] ?: false
        }

    suspend fun setPopupShown() {
        context.notificationPrefs.edit { prefs ->
            prefs[KEY_PERMISSION_SHOWN] = true
        }
    }
}