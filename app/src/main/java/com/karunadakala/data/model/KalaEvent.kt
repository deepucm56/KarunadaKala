package com.karunadakala.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class KalaEvent(
    val id: String = "",
    val title: String = "",
    val artForm: String = "",
    val type: EventType = EventType.PERFORMANCE,
    val description: String = "",
    val date: String = "",
    val time: String = "",
    val venue: String = "",
    val district: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val imageUrl: String = "",
    val organizer: String = "",
    val contactPhone: String = "",
    val registrationUrl: String = "",
    val isFree: Boolean = true,
    val price: Double = 0.0,
    val capacity: Int = 0,
    val registeredCount: Int = 0,
    val instructorName: String = "",
    val duration: String = ""
) : Parcelable

enum class EventType(val displayName: String) {
    PERFORMANCE("Performance"),
    WORKSHOP("Workshop"),
    FESTIVAL("Festival"),
    EXHIBITION("Exhibition")
}
