package com.example.sgbvproject

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object AdminSeeder {
    fun seed(adminDao: AdminDao) {
        CoroutineScope(Dispatchers.IO).launch {
            val defaultAdmin = Admin(username = "admin", password = "admin1234")
            adminDao.insertAdmin(defaultAdmin)
        }
    }
}
