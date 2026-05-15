package com.karunadakala.ui.artisan

import androidx.navigation.NavDirections
import com.karunadakala.R

class ArtisanDetailFragmentDirections private constructor() {
    companion object {
        fun actionArtisanDetailToWorkshopSignup(
            eventId: String,
            eventName: String
        ): NavDirections = ActionArtisanDetailToWorkshopSignup(eventId, eventName)
    }

    private data class ActionArtisanDetailToWorkshopSignup(
        val eventId: String,
        val eventName: String
    ) : NavDirections {
        override val actionId: Int = R.id.action_map_to_artisanDetail
        override val arguments: android.os.Bundle
            get() = android.os.Bundle().apply {
                putString("eventId", eventId)
                putString("eventName", eventName)
            }
    }
}
