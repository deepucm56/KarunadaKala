package com.karunadakala.ui.events

import android.os.Bundle
import androidx.navigation.NavDirections
import com.karunadakala.R
import kotlin.Int
import kotlin.String

public class EventsFragmentDirections private constructor() {
  private data class ActionEventsToWorkshopSignup(
    public val eventId: String = "",
    public val eventName: String = "",
  ) : NavDirections {
    public override val actionId: Int = R.id.action_events_to_workshopSignup

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("eventId", this.eventId)
        result.putString("eventName", this.eventName)
        return result
      }
  }

  public companion object {
    public fun actionEventsToWorkshopSignup(eventId: String = "", eventName: String = ""):
        NavDirections = ActionEventsToWorkshopSignup(eventId, eventName)
  }
}
