package com.karunadakala.data.firebase

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.karunadakala.data.model.KalaEvent
import com.karunadakala.data.model.WorkshopRegistration
import kotlinx.coroutines.tasks.await

/**
 * Firebase Firestore Repository
 *
 * SETUP INSTRUCTIONS:
 * 1. Create a Firebase project at https://console.firebase.google.com
 * 2. Add an Android app with package name: com.karunadakala
 * 3. Download google-services.json and place in app/ folder
 * 4. Enable Firestore Database in Firebase console
 * 5. Set Firestore rules for development:
 *    rules_version = '2';
 *    service cloud.firestore {
 *      match /databases/{database}/documents {
 *        match /{document=**} {
 *          allow read, write: if true;  // Change for production
 *        }
 *      }
 *    }
 *
 * FIRESTORE COLLECTIONS:
 * - art_forms: ArtForm objects
 * - artisans: Artisan objects
 * - events: KalaEvent objects
 * - registrations: WorkshopRegistration objects
 * - community_events: User-submitted events (community contributions)
 */
class FirebaseRepository {

    private val db: FirebaseFirestore = Firebase.firestore

    // ======== EVENTS ========

    /**
     * Fetch all events from Firestore.
     * Falls back to local data if Firestore is unavailable.
     */
    suspend fun getEventsFromFirestore(): Result<List<KalaEvent>> {
        return try {
            val snapshot = db.collection("events")
                .orderBy("date")
                .get()
                .await()
            val events = snapshot.documents.mapNotNull { doc ->
                doc.toObject(KalaEvent::class.java)?.copy(id = doc.id)
            }
            Result.success(events)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Submit a new community-contributed event.
     */
    suspend fun submitCommunityEvent(event: KalaEvent): Result<String> {
        return try {
            val docRef = db.collection("community_events").add(event).await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ======== REGISTRATIONS ========

    /**
     * Submit a workshop registration.
     */
    suspend fun submitRegistration(registration: WorkshopRegistration): Result<String> {
        return try {
            val docRef = db.collection("registrations")
                .add(registration)
                .await()
            Result.success(docRef.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Get all registrations for a specific event.
     */
    suspend fun getRegistrationsForEvent(eventId: String): Result<List<WorkshopRegistration>> {
        return try {
            val snapshot = db.collection("registrations")
                .whereEqualTo("eventId", eventId)
                .get()
                .await()
            val registrations = snapshot.documents.mapNotNull { doc ->
                doc.toObject(WorkshopRegistration::class.java)?.copy(id = doc.id)
            }
            Result.success(registrations)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ======== ARTISANS ========

    /**
     * Fetch artisans from Firestore.
     * This allows community contributions of new artisan profiles.
     */
    suspend fun getArtisansFromFirestore(): Result<List<Map<String, Any>>> {
        return try {
            val snapshot = db.collection("artisans").get().await()
            val artisans = snapshot.documents.mapNotNull { it.data }
            Result.success(artisans)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // ======== SEED DATA ========

    /**
     * Seed Firestore with initial data (run once during setup).
     * Call this from a developer/admin screen only.
     */
    suspend fun seedEventsToFirestore(events: List<KalaEvent>) {
        val batch = db.batch()
        events.forEach { event ->
            val docRef = db.collection("events").document(event.id)
            batch.set(docRef, event)
        }
        batch.commit().await()
    }
}
