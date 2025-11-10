package com.skorovnavi.movie_library.ui.screen.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skorovnavi.movie_library.data.remote.UserProfile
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
                    resumeUrl = profile.resumeUrl
                )
            }
        }
    }

    fun onNameChange(value: String) = _state.update { it.copy(name = value) }
    fun onPositionChange(value: String) = _state.update { it.copy(position = value) }
    fun onResumeUrlChange(value: String) = _state.update { it.copy(resumeUrl = value) }
    fun onPhotoUriChange(value: String) = _state.update { it.copy(photoUri = value) }

    fun saveProfile() {
        viewModelScope.launch {
            val profile = UserProfile(
                name = _state.value.name,
                position = _state.value.position,
                photoUri = _state.value.photoUri,
                resumeUrl = _state.value.resumeUrl
            )
            saveProfileUseCase(profile)
        }
    }
}

data class ProfileState(
    val name: String = "",
    val position: String = "",
    val photoUri: String = "",
    val resumeUrl: String = ""
)