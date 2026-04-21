package com.example.minitvapp.data.local.reportsdatasource.impl

import com.example.minitvapp.data.local.db.dao.VideoReportDao
import com.example.minitvapp.data.local.reportsdatasource.ReportsDataSource
import com.example.minitvapp.data.local.db.models.Report
import javax.inject.Inject

class ReportsDataSourceImpl @Inject constructor(
    private val videoReportDao: VideoReportDao
): ReportsDataSource {
    override suspend fun saveReport(report: Report) {
        videoReportDao.insert(report)
    }
}