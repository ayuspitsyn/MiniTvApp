package com.example.minitvapp.data.repository.di

import com.example.minitvapp.data.repository.VideoRepositoryImpl
import com.example.minitvapp.domain.repository.VideoRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {

    @Singleton
    @Binds
    fun bindsMeasureArchiveRepository(
        impl: VideoRepositoryImpl
    ) : VideoRepository

}