package com.example.sgbvproject

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

object FirestoreRepository {
    private val db = FirebaseFirestore.getInstance()
    private val reportsCollection = db.collection("reports")

    suspend fun saveReport(incident: Incident) {
        val data = hashMapOf(
            "title"       to incident.title,
            "description" to incident.description,
            "timestamp"   to incident.timestamp,
            "status"      to "pending"
        )
        reportsCollection.add(data).await()
    }

    fun getAllReports(): Flow<List<FirestoreReport>> = callbackFlow {
        val listener = reportsCollection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val reports = snapshot?.documents?.map { doc ->
                    FirestoreReport(
                        id          = doc.id,
                        title       = doc.getString("title") ?: "Unknown",
                        description = doc.getString("description") ?: "",
                        timestamp   = doc.getLong("timestamp") ?: 0L,
                        status      = doc.getString("status") ?: "pending"
                    )
                } ?: emptyList()
                trySend(reports)
            }
        awaitClose { listener.remove() }
    }

    suspend fun updateStatus(reportId: String, status: String) {
        reportsCollection.document(reportId).update("status", status).await()
    }
}
