package com.example.minitvapp.ui

import com.example.minitvapp.domain.models.Video

class MainScreenContract {

    sealed interface UiState {
        data object Loading: UiState
        data class Error(val reasonResId: Int): UiState
        data class Content(
            val video: Video,
            val videoUri: String,
            val lastPlaybackPosition: Long = 0L
        ): UiState
    }

    sealed interface Action {
        data object LoadNextVideo: Action
        data class SavePlaybackPosition(val position: Long): Action
    }
}