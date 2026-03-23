package com.example.sgbvproject

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "admin_metrics")
data class AdminMetric(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val totalReports: Int,
    val pendingReports: Int,
    val resolvedReports: Int
)
