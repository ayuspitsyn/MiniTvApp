package com.example.minitvapp.data.remote.videodatasource.di

import com.example.minitvapp.data.remote.videodatasource.VideoDataSource
import com.example.minitvapp.data.remote.videodatasource.impl.VideoDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface VideoDataSourceModule {

    @Binds
    @Singleton
    fun bindVideoDataSource(
        videoDataSourceImpl: VideoDataSourceImpl
    ): VideoDataSource

}