package com.example.sgbvproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        database = AppDatabase.getInstance(this)

        lifecycleScope.launch {
            AdminSeeder.seed(database.adminDao())
        }

        setContent {
            NavigationManager(
                metricDao = database.adminMetricDao(),
                adminDao = database.adminDao()
            )
        }
    }
}
