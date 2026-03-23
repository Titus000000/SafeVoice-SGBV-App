package com.example.sgbvproject

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AdminDao {
    @Insert
    suspend fun insertAdmin(admin: Admin)

    @Query("SELECT * FROM admins WHERE username = :username AND password = :password")
    suspend fun login(username: String, password: String): Admin?

    @Query("UPDATE admins SET password = :newPassword WHERE username = :username")
    suspend fun changePassword(username: String, newPassword: String)
}
