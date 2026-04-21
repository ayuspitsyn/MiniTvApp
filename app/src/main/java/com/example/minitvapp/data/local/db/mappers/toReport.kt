package com.example.minitvapp.data.local.db.mappers

import com.example.minitvapp.data.local.db.models.Report
import com.example.minitvapp.domain.models.Video
import java.util.Calendar

fun Video.toReport(): Report {
    return Report(
        id = 0,
        id_video = videoId,
        video_name = videoIdentifier,
        startTime = Calendar.getInstance().timeInMillis
    )
}