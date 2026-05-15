package com.karunadakala.data.repository

import com.karunadakala.data.model.ArtFormCategory
import com.karunadakala.data.model.Artisan
import com.karunadakala.data.model.ArtisanType

object ArtisanRepository {

    fun getAllArtisans(): List<Artisan> = listOf(
        Artisan(
            id = "artisan_001",
            name = "Ravi Kumar",
            artForm = "Channapatna Toys",
            artFormCategory = ArtFormCategory.HANDICRAFT,
            location = "Channapatna Workshop, Ramanagara",
            district = "Ramanagara",
            latitude = 12.6520,
            longitude = 77.2090,
            phone = "+91 9876543210",
            email = "ravi@channapatnatoys.com",
            bio = "Master craftsman with 25 years of experience creating traditional Channapatna toys. Has trained over 200 students and received the State Crafts Award.",
            profileImageUrl = "",
            yearsExperience = 25,
            rating = 4.9f,
            reviewCount = 120,
            workshopsConducted = 45,
            studentsTrained = 200,
            awards = listOf("Karnataka Rajyotsava Award 2019", "National Crafts Award 2021"),
            isOpen = true,
            workshopAvailable = true,
            type = ArtisanType.WORKSHOP
        ),
        Artisan(
            id = "artisan_002",
            name = "Sridevi Rao",
            artForm = "Ilkal Weaving",
            artFormCategory = ArtFormCategory.TEXTILE,
            location = "Ilkal Weavers Cooperative, Bagalkot",
            district = "Bagalkot",
            latitude = 16.0600,
            longitude = 76.1200,
            phone = "+91 9845123456",
            email = "sridevi@ilkalweavers.org",
            bio = "Master weaver specializing in traditional Ilkal sarees with the distinctive Tope Teni pallu. Fourth generation weaver continuing family tradition.",
            profileImageUrl = "",
            yearsExperience = 30,
            rating = 4.8f,
            reviewCount = 85,
            workshopsConducted = 30,
            studentsTrained = 150,
            awards = listOf("National Award for Master Craftsperson 2018"),
            isOpen = true,
            workshopAvailable = true,
            type = ArtisanType.WORKSHOP
        ),
        Artisan(
            id = "artisan_003",
            name = "Gururaj Shetty",
            artForm = "Yakshagana",
            artFormCategory = ArtFormCategory.PERFORMING_ART,
            location = "Yakshagana Kendra, Udupi",
            district = "Udupi",
            latitude = 13.3409,
            longitude = 74.7421,
            phone = "+91 9741234567",
            email = "gururaj@yakshagana.in",
            bio = "Senior Yakshagana performer with 35 years on stage. Specializes in the Tenkutittu style of Yakshagana. Trained by legendary Keremane Shambhu Hegde.",
            profileImageUrl = "",
            yearsExperience = 35,
            rating = 5.0f,
            reviewCount = 200,
            workshopsConducted = 60,
            studentsTrained = 300,
            awards = listOf("Rajyotsava Award", "Yakshagana Ratna 2020"),
            isOpen = false,
            workshopAvailable = true,
            type = ArtisanType.PERFORMANCE
        ),
        Artisan(
            id = "artisan_004",
            name = "Basavaiah Gowda",
            artForm = "Dollu Kunitha",
            artFormCategory = ArtFormCategory.FOLK_DANCE,
            location = "Dollu Kunitha Cultural Center, Tumkur",
            district = "Tumkur",
            latitude = 13.3379,
            longitude = 77.1173,
            phone = "+91 9632145678",
            email = "basavaiah@dollukunitha.org",
            bio = "Leader of a 16-member Dollu Kunitha troupe. Has performed at national and international festivals. Trains youth in the Kuruba community's sacred drum dance.",
            profileImageUrl = "",
            yearsExperience = 20,
            rating = 4.7f,
            reviewCount = 65,
            workshopsConducted = 25,
            studentsTrained = 100,
            awards = listOf("Karnataka Folk Arts Award 2022"),
            isOpen = true,
            workshopAvailable = true,
            type = ArtisanType.PERFORMANCE
        ),
        Artisan(
            id = "artisan_005",
            name = "Mohammed Yunus",
            artForm = "Bidriware",
            artFormCategory = ArtFormCategory.HANDICRAFT,
            location = "Bidar Crafts Market, Bidar",
            district = "Bidar",
            latitude = 17.9159,
            longitude = 77.5199,
            phone = "+91 9901234567",
            email = "yunus@bidricraft.com",
            bio = "Third generation Bidriware master craftsman. Creates intricate silver inlay work on zinc-copper alloy pieces. Exporter of Bidriware to 15 countries.",
            profileImageUrl = "",
            yearsExperience = 22,
            rating = 4.9f,
            reviewCount = 95,
            workshopsConducted = 40,
            studentsTrained = 120,
            awards = listOf("National Award for Bidriware 2017", "Export Excellence Award"),
            isOpen = true,
            workshopAvailable = true,
            type = ArtisanType.WORKSHOP
        ),
        Artisan(
            id = "artisan_006",
            name = "Kavitha Devi",
            artForm = "Mysore Painting",
            artFormCategory = ArtFormCategory.PAINTING,
            location = "Mysore Painting Studio, Mysuru",
            district = "Mysuru",
            latitude = 12.2958,
            longitude = 76.6394,
            phone = "+91 9845678901",
            email = "kavitha@mysorepaintings.art",
            bio = "Classical Mysore painter known for intricate gold-leaf work depicting Hindu deities. Has exhibited in Paris, London and New York.",
            profileImageUrl = "",
            yearsExperience = 18,
            rating = 4.8f,
            reviewCount = 110,
            workshopsConducted = 35,
            studentsTrained = 90,
            awards = listOf("Mysore Dasara Cultural Award", "State Artists Award 2020"),
            isOpen = true,
            workshopAvailable = true,
            type = ArtisanType.WORKSHOP
        ),
        Artisan(
            id = "artisan_007",
            name = "Shivappa Naik",
            artForm = "Kinnala Toys",
            artFormCategory = ArtFormCategory.HANDICRAFT,
            location = "Kinhal Craft Village, Koppal",
            district = "Koppal",
            latitude = 15.3547,
            longitude = 76.1566,
            phone = "+91 9741567890",
            email = "shivappa@kinhalcraft.org",
            bio = "Renowned Kinhal toy maker preserving the traditional liquid-gold painting technique. Workshops conducted to train rural youth in North Karnataka.",
            profileImageUrl = "",
            yearsExperience = 28,
            rating = 4.6f,
            reviewCount = 55,
            workshopsConducted = 20,
            studentsTrained = 80,
            awards = listOf("Karnataka Shilpakala Award 2019"),
            isOpen = true,
            workshopAvailable = true,
            type = ArtisanType.WORKSHOP
        )
    )

    fun getArtisanById(id: String): Artisan? = getAllArtisans().find { it.id == id }

    fun getArtisansByType(type: ArtisanType): List<Artisan> =
        getAllArtisans().filter { it.type == type }

    fun getArtisansByCategory(category: ArtFormCategory): List<Artisan> =
        getAllArtisans().filter { it.artFormCategory == category }

    fun searchArtisans(query: String): List<Artisan> {
        val lower = query.lowercase()
        return getAllArtisans().filter {
            it.name.lowercase().contains(lower) ||
                    it.artForm.lowercase().contains(lower) ||
                    it.district.lowercase().contains(lower) ||
                    it.location.lowercase().contains(lower)
        }
    }
}
