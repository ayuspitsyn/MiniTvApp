package com.example.minitvapp.ui

import android.os.Bundle
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.example.minitvapp.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import com.example.minitvapp.ui.MainScreenContract.*

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val viewModel: MainViewModel by viewModels()
    private var player: ExoPlayer? = null

    private lateinit var binding: ActivityMainBinding

    private val playerListener = object : Player.Listener {
        override fun onPlaybackStateChanged(playbackState: Int) {
            if (playbackState == Player.STATE_ENDED) {
                viewModel.handleAction(Action.LoadNextVideo)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            insets
        }

        observeState()
    }

    override fun onStart() {
        super.onStart()
        if (player == null) {
            initializePlayer()
        }
    }

    override fun onStop() {
        super.onStop()
        releasePlayer()
    }

    private fun initializePlayer() {
        player = ExoPlayer.Builder(this).build().apply {
            addListener(playerListener)
            setVideoSurfaceView(binding.surfaceView)
        }
    }

    private fun releasePlayer() {
        player?.let {
            if (it.playbackState != Player.STATE_ENDED) {
                viewModel.handleAction(Action.SavePlaybackPosition(it.currentPosition))
            }
            it.removeListener(playerListener)
            it.release()
        }
        player = null
    }

    private fun observeState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    render(state)
                }
            }
        }
    }

    private fun render(state: UiState) = when (state) {
        is UiState.Loading -> renderLoading()
        is UiState.Error -> renderError(state.reasonResId)
        is UiState.Content -> renderContent(state)
    }

    private fun renderLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.errorTextView.visibility = View.GONE
        binding.surfaceView.visibility = View.GONE
    }

    private fun renderError(reasonResId: Int) {
        binding.progressBar.visibility = View.GONE
        binding.errorTextView.visibility = View.VISIBLE
        binding.surfaceView.visibility = View.GONE
        binding.errorTextView.setText(reasonResId)
    }

    private fun renderContent(state: UiState.Content) {
        binding.progressBar.visibility = View.GONE
        binding.errorTextView.visibility = View.GONE
        binding.surfaceView.visibility = View.VISIBLE

        val currentPlayer = player ?: return

        val isNewVideo = currentPlayer.currentMediaItem?.mediaId != state.video.videoIdentifier
        if (isNewVideo) {
            val mediaItem = MediaItem.Builder()
                .setUri(state.videoUri)
                .setMediaId(state.video.videoIdentifier)
                .build()
            currentPlayer.setMediaItem(mediaItem)

            if (state.lastPlaybackPosition > 0) {
                currentPlayer.seekTo(state.lastPlaybackPosition)
            }

            currentPlayer.prepare()
        }
        currentPlayer.playWhenReady = true
    }
}