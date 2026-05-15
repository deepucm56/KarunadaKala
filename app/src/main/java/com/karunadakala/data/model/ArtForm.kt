package com.karunadakala.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ArtForm(
    val id: String = "",
    val name: String = "",
    val kannada_name: String = "",
    val category: ArtFormCategory = ArtFormCategory.PERFORMING_ART,
    val shortDescription: String = "",
    val fullDescription: String = "",
    val origin: String = "",
    val region: String = "",
    val history: String = "",
    val significance: String = "",
    val imageUrl: String = "",
    val imageResId: Int? = null,
    val videoUrl: String = "",
    val thumbnailUrl: String = "",
    val tags: List<String> = emptyList(),
    val relatedArtisanIds: List<String> = emptyList(),
    val giTagged: Boolean = false,
    val isUnescoRecognized: Boolean = false,
    val featuredArtists: List<String> = emptyList()
) : Parcelable

enum class ArtFormCategory(val displayName: String, val colorResName: String) {
    PERFORMING_ART("PERFORMING ART", "chip_performing_art"),
    HANDICRAFT("HANDICRAFT", "chip_handicraft"),
    FOLK_DANCE("FOLK DANCE", "chip_folk_dance"),
    CLASSICAL_MUSIC("CLASSICAL MUSIC", "chip_music"),
    TEXTILE("TEXTILE", "chip_textile"),
    PAINTING("PAINTING", "chip_textile")
}
