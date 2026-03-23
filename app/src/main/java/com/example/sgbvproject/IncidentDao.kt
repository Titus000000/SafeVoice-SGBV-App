package com.example.sgbvproject

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface IncidentDao {
    @Insert
    suspend fun insertIncident(incident: Incident)

    @Query("SELECT * FROM incidents ORDER BY timestamp DESC")
    fun getAllIncidents(): Flow<List<Incident>>

    @Query("SELECT COUNT(*) FROM incidents")
    fun getTotalCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM incidents WHERE title = :type")
    fun getCountByType(type: String): Flow<Int>
}
