package com.pitchpulse.ai.data.remote

import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.pitchpulse.ai.data.model.PitchBriefDto
import com.pitchpulse.ai.domain.model.PitchBrief
import com.pitchpulse.ai.domain.model.PitchStatus
import com.pitchpulse.ai.domain.model.ValidationReport
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestorePitchDataSource @Inject constructor(
    private val firestore: FirebaseFirestore,
) {
    private val collection = firestore.collection(COLLECTION_PITCH_BRIEFS)

    suspend fun submitPitch(pitch: String, targetCustomer: String): PitchBrief {
        val docRef = collection.document()
        val now = Timestamp.now()
        val dto = PitchBriefDto(
            id = docRef.id,
            pitch = pitch,
            targetCustomer = targetCustomer,
            status = PitchStatus.SUBMITTED.value,
            createdAt = now,
        )
        docRef.set(dto).await()
        return dto.toDomain()
    }

    suspend fun markAnalyzing(pitchId: String) {
        collection.document(pitchId)
            .update("status", PitchStatus.ANALYZING.value)
            .await()
    }

    suspend fun saveAnalysis(pitchId: String, report: ValidationReport) {
        collection.document(pitchId).update(
            mapOf(
                "problem" to report.problemStatement,
                "solution" to report.proposedSolution,
                "targetCustomer" to report.targetCustomerSummary,
                "assumptions" to report.keyAssumptions,
                "biggestRisk" to report.biggestRisk,
                "competitorSummary" to report.marketHypotheses,
                "interviewQuestions" to report.interviewQuestions,
                "status" to PitchStatus.COMPLETED.value,
            ),
        ).await()
    }

    suspend fun markFailed(pitchId: String) {
        collection.document(pitchId)
            .update("status", PitchStatus.FAILED.value)
            .await()
    }

    suspend fun getPitchById(pitchId: String): PitchBrief {
        val snapshot = collection.document(pitchId).get().await()
        val dto = snapshot.toObject(PitchBriefDto::class.java)
            ?: throw NoSuchElementException("Pitch brief $pitchId not found in Firestore.")
        return dto.copy(id = snapshot.id).toDomain()
    }

    fun observePitch(pitchId: String): Flow<PitchBrief?> = callbackFlow {
        val listener = collection.document(pitchId).addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            if (snapshot != null && snapshot.exists()) {
                val dto = snapshot.toObject(PitchBriefDto::class.java)
                trySend(dto?.copy(id = snapshot.id)?.toDomain())
            } else {
                trySend(null)
            }
        }
        awaitClose { listener.remove() }
    }

    fun observeApprovedBriefs(): Flow<List<PitchBrief>> = callbackFlow {
        val listener = collection
            .whereEqualTo("approved", true)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val items = snapshot?.documents
                    ?.mapNotNull { doc ->
                        doc.toObject(PitchBriefDto::class.java)
                            ?.copy(id = doc.id)
                            ?.toDomain()
                    }
                    ?.sortedByDescending { it.createdAtMillis }
                    ?: emptyList()
                trySend(items)
            }
        awaitClose { listener.remove() }
    }

    suspend fun approveBrief(pitchId: String, editedQuestions: List<String>) {
        collection.document(pitchId).update(
            mapOf(
                "interviewQuestions" to editedQuestions,
                "approved" to true,
                "status" to PitchStatus.APPROVED.value,
            ),
        ).await()
    }

    companion object {
        const val COLLECTION_PITCH_BRIEFS = "pitch_briefs"
    }
}
