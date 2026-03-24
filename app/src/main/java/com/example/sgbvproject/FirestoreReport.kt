package com.example.sgbvproject

data class FirestoreReport(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val timestamp: Long = 0L,
    val status: String = "pending"
)
