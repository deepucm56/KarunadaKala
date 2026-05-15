package com.karunadakala.data.model

data class WorkshopRegistration(
    val id: String = "",
    val eventId: String = "",
    val eventName: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val experienceLevel: String = "",
    val message: String = "",
    val timestamp: Long = System.currentTimeMillis(),
    val status: RegistrationStatus = RegistrationStatus.PENDING
)

enum class RegistrationStatus {
    PENDING, CONFIRMED, CANCELLED
}

enum class ExperienceLevel(val displayName: String) {
    BEGINNER("Beginner – No prior experience"),
    INTERMEDIATE("Intermediate – Some background"),
    ADVANCED("Advanced – Experienced practitioner"),
    PROFESSIONAL("Professional – Seeking mastery")
}
