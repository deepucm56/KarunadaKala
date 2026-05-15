package com.karunadakala.ui.catalog

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.String
import kotlin.jvm.JvmStatic

public data class ArtFormDetailFragmentArgs(
  public val artFormId: String,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putString("artFormId", this.artFormId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("artFormId", this.artFormId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): ArtFormDetailFragmentArgs {
      bundle.setClassLoader(ArtFormDetailFragmentArgs::class.java.classLoader)
      val __artFormId : String?
      if (bundle.containsKey("artFormId")) {
        __artFormId = bundle.getString("artFormId")
        if (__artFormId == null) {
          throw IllegalArgumentException("Argument \"artFormId\" is marked as non-null but was passed a null value.")
        }
      } else {
        throw IllegalArgumentException("Required argument \"artFormId\" is missing and does not have an android:defaultValue")
      }
      return ArtFormDetailFragmentArgs(__artFormId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): ArtFormDetailFragmentArgs {
      val __artFormId : String?
      if (savedStateHandle.contains("artFormId")) {
        __artFormId = savedStateHandle["artFormId"]
        if (__artFormId == null) {
          throw IllegalArgumentException("Argument \"artFormId\" is marked as non-null but was passed a null value")
        }
      } else {
        throw IllegalArgumentException("Required argument \"artFormId\" is missing and does not have an android:defaultValue")
      }
      return ArtFormDetailFragmentArgs(__artFormId)
    }
  }
}
