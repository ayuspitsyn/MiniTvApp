package com.example.minitvapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.minitvapp.R
import com.example.minitvapp.domain.repository.VideoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val videoRepository: VideoRepository
) : ViewModel() {

    private var _uiState: MutableStateFlow<MainScreenContract.UiState> =
        MutableStateFlow(MainScreenContract.UiState.Loading)
    val uiState: StateFlow<MainScreenContract.UiState> = _uiState.asStateFlow()

    init {
        loadNextVideo()
    }

    fun handleAction(action: MainScreenContract.Action) {
        when (action) {
            is MainScreenContract.Action.LoadNextVideo -> loadNextVideo()
            is MainScreenContract.Action.SavePlaybackPosition -> savePlaybackPosition(action.position)
        }
    }

    private fun loadNextVideo() {
        viewModelScope.launch {
            val currentState = _uiState.value
            val currentVideo =
                if (currentState is MainScreenContract.UiState.Content)
                    currentState.video
                else
                    null
            
            val video = videoRepository.getNextVideo(currentVideo)
            if (video == null) {
                _uiState.value = MainScreenContract.UiState.Error(R.string.error_no_videos)
            } else {
                videoRepository.markAsStarted(video)
                _uiState.value = MainScreenContract.UiState.Content(
                    video = video,
                    videoUri = ASSETS_PATH + video.videoIdentifier,
                    lastPlaybackPosition = 0L
                )
            }
        }
    }

    private fun savePlaybackPosition(position: Long) {
        val currentState = _uiState.value
        if (currentState is MainScreenContract.UiState.Content) {
            _uiState.update { currentState.copy(lastPlaybackPosition = position) }
        }
    }

    companion object {
        private const val ASSETS_PATH = "asset:///videos/"
    }

}