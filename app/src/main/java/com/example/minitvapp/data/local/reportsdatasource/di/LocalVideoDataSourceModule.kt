package com.example.minitvapp.data.local.reportsdatasource.di

import com.example.minitvapp.data.local.reportsdatasource.ReportsDataSource
import com.example.minitvapp.data.local.reportsdatasource.impl.ReportsDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalVideoDataSourceModule {

    @Binds
    @Singleton
    abstract fun bindLocalVideoDataSource(
        impl: ReportsDataSourceImpl
    ): ReportsDataSource
}