package com.skorovnavi.movie_library.presentation.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skorovnavi.movie_library.domain.model.UserProfile
import com.skorovnavi.movie_library.domain.usecase.ObserveProfileUseCase
import com.skorovnavi.movie_library.domain.usecase.SaveProfileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val observeProfileUseCase: ObserveProfileUseCase,
    private val saveProfileUseCase: SaveProfileUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state

    init {
        viewModelScope.launch {
            observeProfileUseCase().collect { profile ->
                _state.value = ProfileState(
                    name = profile.name,
                    position = profile.position,
                    photoUri = profile.photoUri,
                    resumeUrl = profile.resumeUrl,
                    notificationTime = profile.notificationTime,
                )
            }
        }
    }

    fun onNameChange(value: String) = _state.update { it.copy(name = value) }
    fun onPositionChange(value: String) = _state.update { it.copy(position = value) }
    fun onResumeUrlChange(value: String) = _state.update { it.copy(resumeUrl = value) }
    fun onPhotoUriChange(value: String) = _state.update { it.copy(photoUri = value) }

    fun updateNotificationTime(value: String) {
        _state.update { current ->
            current.copy(
                notificationTime = value,
                notificationTimeError = null
            )
        }
    }

    fun saveProfile(): Boolean {
        val snapshot = _state.value

        if (snapshot.notificationTime.isNotEmpty()) {
            val isValid = isTimeFormatCorrect(snapshot.notificationTime)
            if (!isValid) {
                _state.update { it.copy(notificationTimeError = "Неверный формат времени") }
                return false
            }
        }

        _state.update { it.copy(notificationTimeError = null) }

        viewModelScope.launch {
            val updated = UserProfile(
                name = snapshot.name,
                position = snapshot.position,
                photoUri = snapshot.photoUri,
                resumeUrl = snapshot.resumeUrl,
                notificationTime = snapshot.notificationTime
            )
            saveProfileUseCase(updated)
        }

        return true
    }

    private fun isTimeFormatCorrect(value: String): Boolean {
        if (!value.contains(":") || value.length != 5) return false

        val (hoursStr, minutesStr) = value.split(":")

        val hours = hoursStr.toIntOrNull() ?: return false
        val minutes = minutesStr.toIntOrNull() ?: return false

        return hours in 0..23 && minutes in 0..59
    }
}

data class ProfileState(
    val name: String = "",
    val position: String = "",
    val photoUri: String = "",
    val resumeUrl: String = "",
    val notificationTime: String = "",
    val notificationTimeError: String? = null,
)