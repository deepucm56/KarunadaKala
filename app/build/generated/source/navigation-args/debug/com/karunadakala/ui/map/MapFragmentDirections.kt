package com.karunadakala.ui.map

import android.os.Bundle
import androidx.navigation.NavDirections
import com.karunadakala.R
import kotlin.Int
import kotlin.String

public class MapFragmentDirections private constructor() {
  private data class ActionMapToArtisanDetail(
    public val artisanId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_map_to_artisanDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("artisanId", this.artisanId)
        return result
      }
  }

  public companion object {
    public fun actionMapToArtisanDetail(artisanId: String): NavDirections =
        ActionMapToArtisanDetail(artisanId)
  }
}
