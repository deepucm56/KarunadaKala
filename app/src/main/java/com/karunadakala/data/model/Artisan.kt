package com.karunadakala.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Artisan(
    val id: String = "",
    val name: String = "",
    val artForm: String = "",
    val artFormCategory: ArtFormCategory = ArtFormCategory.HANDICRAFT,
    val location: String = "",
    val district: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val phone: String = "",
    val email: String = "",
    val bio: String = "",
    val profileImageUrl: String = "",
    val galleryImages: List<String> = emptyList(),
    val yearsExperience: Int = 0,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val workshopsConducted: Int = 0,
    val studentsTrained: Int = 0,
    val awards: List<String> = emptyList(),
    val products: List<Product> = emptyList(),
    val isOpen: Boolean = true,
    val workshopAvailable: Boolean = false,
    val type: ArtisanType = ArtisanType.WORKSHOP
) : Parcelable

@Parcelize
data class Product(
    val id: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val imageUrl: String = "",
    val description: String = ""
) : Parcelable

enum class ArtisanType(val displayName: String) {
    WORKSHOP("Workshop"),
    PERFORMANCE("Performance"),
    ARTISAN("Artisan")
}
