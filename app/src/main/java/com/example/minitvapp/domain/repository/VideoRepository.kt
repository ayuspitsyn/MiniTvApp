package com.example.minitvapp.domain.repository

import com.example.minitvapp.domain.models.Video

interface VideoRepository {
    suspend fun getNextVideo(currentVideo: Video?): Video?
    suspend fun markAsStarted(currentVideo: Video)
}