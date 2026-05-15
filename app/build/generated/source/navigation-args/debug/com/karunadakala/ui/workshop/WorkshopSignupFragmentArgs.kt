package com.karunadakala.ui.workshop

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class WorkshopSignupFragmentArgs(
  public val eventId: String = "",
  public val eventName: String = "",
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("eventId", this.eventId)
    result.putString("eventName", this.eventName)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("eventId", this.eventId)
    result.set("eventName", this.eventName)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): WorkshopSignupFragmentArgs {
      bundle.setClassLoader(WorkshopSignupFragmentArgs::class.java.classLoader)
      val __eventId : String?
      if (bundle.containsKey("eventId")) {
        __eventId = bundle.getString("eventId")
        if (__eventId == null) {
          throw IllegalArgumentException("Argument \"eventId\" is marked as non-null but was passed a null value.")
        }
      } else {
        __eventId = ""
      }
      val __eventName : String?
      if (bundle.containsKey("eventName")) {
        __eventName = bundle.getString("eventName")
        if (__eventName == null) {
          throw IllegalArgumentException("Argument \"eventName\" is marked as non-null but was passed a null value.")
        }
      } else {
        __eventName = ""
      }
      return WorkshopSignupFragmentArgs(__eventId, __eventName)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle):
        WorkshopSignupFragmentArgs {
      val __eventId : String?
      if (savedStateHandle.contains("eventId")) {
        __eventId = savedStateHandle["eventId"]
        if (__eventId == null) {
          throw IllegalArgumentException("Argument \"eventId\" is marked as non-null but was passed a null value")
        }
      } else {
        __eventId = ""
      }
      val __eventName : String?
      if (savedStateHandle.contains("eventName")) {
        __eventName = savedStateHandle["eventName"]
        if (__eventName == null) {
          throw IllegalArgumentException("Argument \"eventName\" is marked as non-null but was passed a null value")
        }
      } else {
        __eventName = ""
      }
      return WorkshopSignupFragmentArgs(__eventId, __eventName)
    }
  }
}
