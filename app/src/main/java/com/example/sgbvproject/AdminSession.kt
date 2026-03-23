package com.example.sgbvproject

object AdminSession {
    private var loggedIn: Boolean = false
    private var currentAdmin: Admin? = null

    fun login(admin: Admin) {
        loggedIn = true
        currentAdmin = admin
    }

    fun logout() {
        loggedIn = false
        currentAdmin = null
    }

    fun isLoggedIn(): Boolean {
        return loggedIn
    }
    
    fun getCurrentAdmin(): Admin? {
        return currentAdmin
    }
}
