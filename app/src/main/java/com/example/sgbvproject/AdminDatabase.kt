package com.example.sgbvproject

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context

@Database(entities = [Admin::class, AdminMetric::class], version = 2, exportSchema = false)
abstract class AdminAppDatabase : RoomDatabase() {
    abstract fun adminDao(): AdminDao
    abstract fun adminMetricDao(): AdminMetricDao

    companion object {
        @Volatile
        private var INSTANCE: AdminAppDatabase? = null

        fun getInstance(context: Context): AdminAppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AdminAppDatabase::class.java,
                    "admin_database"
                ).fallbackToDestructiveMigration(true).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
