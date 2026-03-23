package com.example.sgbvproject

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.sgbvproject.AdminMetric

@Dao
interface AdminMetricDao {
    @Insert
    suspend fun insertMetric(metric: AdminMetric)

    @Query("SELECT * FROM admin_metrics")
    suspend fun getAllMetrics(): List<AdminMetric>
}
