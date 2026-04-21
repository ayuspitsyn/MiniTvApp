package com.example.minitvapp.data.repository

import com.example.minitvapp.data.local.reportsdatasource.ReportsDataSource
import com.example.minitvapp.data.local.db.mappers.toReport
import com.example.minitvapp.data.remote.videodatasource.VideoDataSource
import com.example.minitvapp.domain.models.Video
import com.example.minitvapp.domain.repository.VideoRepository
import javax.inject.Inject

class VideoRepositoryImpl @Inject constructor(
    private val reportsDataSource: ReportsDataSource,
    private val videoDataSource: VideoDataSource
): VideoRepository {

    override suspend fun getNextVideo(currentVideo: Video?): Video? {
        return videoDataSource.getNextVideo(currentVideo)
    }

    override suspend fun markAsStarted(currentVideo: Video) {
        reportsDataSource.saveReport(currentVideo.toReport())
    }

}