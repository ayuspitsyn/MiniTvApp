package com.example.minitvapp.data.local.db.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reports")
data class Report(
    @PrimaryKey(autoGenerate = true) val id: Int,
    @ColumnInfo(name = "id_video") val id_video: Int,
    @ColumnInfo(name = "video_name") val video_name: String,
    @ColumnInfo(name = "startTime") val startTime: Long
)