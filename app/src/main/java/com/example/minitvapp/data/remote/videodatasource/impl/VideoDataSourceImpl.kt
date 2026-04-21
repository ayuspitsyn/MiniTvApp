package com.example.minitvapp.data.remote.videodatasource.impl

import android.content.res.AssetManager
import com.example.minitvapp.app.di.IoDispatcher
import com.example.minitvapp.data.remote.videodatasource.VideoDataSource
import com.example.minitvapp.domain.models.Video
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.IOException
import javax.inject.Inject

class VideoDataSourceImpl @Inject constructor(
    private val assets: AssetManager,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
): VideoDataSource {

    private val mutex = Mutex()

    @Volatile
    private var videos: List<Video>? = null

    override suspend fun getNextVideo(currentVideo: Video?): Video? {
        val list = getVideosList()
        if (list.isEmpty()) return null

        val currentIndex = list.indexOf(currentVideo)
        return when {
            currentIndex == -1 || currentIndex == list.lastIndex -> list.first()
            else -> list[currentIndex + 1]
        }
    }

    private suspend fun getVideosList(): List<Video> {
        videos?.let { return it }
        return mutex.withLock {
            //  Double-checked locking
            videos?.let { return@withLock it }
            val json = getJsonFromAssets(MEDIA_LIST_PATH)
            val list = parseJson(json)
            videos = list
            return@withLock list
        }
    }

    private suspend fun getJsonFromAssets(
        jsonFileName: String
    ): String? = withContext(ioDispatcher){
        val result: String
        try {
            result = assets.open(jsonFileName).bufferedReader().use { it.readText() }
        } catch (ioException: IOException) {
            ioException.printStackTrace()
            return@withContext null
        }
        return@withContext result
    }

    private fun parseJson(json: String?): List<Video> {
        val listType = object : TypeToken<List<Video>>() {}.type
        return Gson().fromJson(json, listType) ?: emptyList()
    }

    companion object {
        const val MEDIA_LIST_PATH = "medialist.json"
    }
}