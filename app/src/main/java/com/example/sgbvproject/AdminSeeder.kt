package com.example.sgbvproject

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object AdminSeeder {
    fun seed(adminDao: AdminDao) {
        CoroutineScope(Dispatchers.IO).launch {
            val existing = adminDao.login("admin", "admin1234")
            if (existing == null) {
                adminDao.insertAdmin(Admin(username = "admin", password = "admin1234"))
            }
        }
    }
}
