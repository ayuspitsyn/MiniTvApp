package com.example.minitvapp.data.local.db.di

import android.content.Context
import androidx.room.Room
import com.example.minitvapp.data.local.db.VideoReportsDb
import com.example.minitvapp.data.local.db.dao.VideoReportDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DbModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext appContext: Context,
    ): VideoReportsDb {
        return Room.databaseBuilder(
            appContext,
            VideoReportsDb::class.java,
            DATABASE_NAME
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }


    @Provides
    fun provideMeasureDao(db: VideoReportsDb): VideoReportDao {
        return db.reportsDao()
    }

    const val DATABASE_NAME = "minitv.db"
}