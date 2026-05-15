package com.karunadakala.ui.artisan

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ArtisanDetailFragmentArgs(
  public val artisanId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("artisanId", this.artisanId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("artisanId", this.artisanId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ArtisanDetailFragmentArgs {
      bundle.setClassLoader(ArtisanDetailFragmentArgs::class.java.classLoader)
      val __artisanId : String?
      if (bundle.containsKey("artisanId")) {
        __artisanId = bundle.getString("artisanId")
        if (__artisanId == null) {
          throw IllegalArgumentException("Argument \"artisanId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"artisanId\" is missing and does not have an android:defaultValue")
      }
      return ArtisanDetailFragmentArgs(__artisanId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ArtisanDetailFragmentArgs {
      val __artisanId : String?
      if (savedStateHandle.contains("artisanId")) {
        __artisanId = savedStateHandle["artisanId"]
        if (__artisanId == null) {
          throw IllegalArgumentException("Argument \"artisanId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"artisanId\" is missing and does not have an android:defaultValue")
      }
      return ArtisanDetailFragmentArgs(__artisanId)
    }
  }
}
