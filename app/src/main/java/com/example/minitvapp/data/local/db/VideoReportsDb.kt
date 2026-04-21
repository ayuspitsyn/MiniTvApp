package com.example.minitvapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.minitvapp.data.local.db.dao.VideoReportDao
import com.example.minitvapp.data.local.db.models.Report

@Database(
    entities = [
        Report::class,
    ],
    version = 1,
    exportSchema = false
)
abstract class VideoReportsDb: RoomDatabase() {

    abstract fun reportsDao(): VideoReportDao
}