package com.karunadakala.ui.catalog

import android.os.Bundle
import androidx.navigation.NavDirections
import com.karunadakala.R
import kotlin.Int
import kotlin.String

public class CatalogFragmentDirections private constructor() {
  private data class ActionCatalogToArtFormDetail(
    public val artFormId: String,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_catalog_to_artFormDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putString("artFormId", this.artFormId)
        return result
      }
  }

  public companion object {
    public fun actionCatalogToArtFormDetail(artFormId: String): NavDirections =
        ActionCatalogToArtFormDetail(artFormId)
  }
}
