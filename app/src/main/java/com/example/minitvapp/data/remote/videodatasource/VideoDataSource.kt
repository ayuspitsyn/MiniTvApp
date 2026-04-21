package com.example.minitvapp.data.remote.videodatasource

import com.example.minitvapp.domain.models.Video

interface VideoDataSource {

    suspend fun getNextVideo(currentVideo: Video?): Video?

}