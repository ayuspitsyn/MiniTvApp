package com.example.minitvapp.data.local.reportsdatasource

import com.example.minitvapp.data.local.db.models.Report

interface ReportsDataSource {
    suspend fun saveReport(report: Report)
}