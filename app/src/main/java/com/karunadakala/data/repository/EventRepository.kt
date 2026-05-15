package com.karunadakala.data.repository

import com.karunadakala.data.model.EventType
import com.karunadakala.data.model.KalaEvent

object EventRepository {

    fun getAllEvents(): List<KalaEvent> = listOf(
        KalaEvent(
            id = "event_001",
            title = "Yakshagana Tenkutittu Performance",
            artForm = "Yakshagana",
            type = EventType.PERFORMANCE,
            description = "Experience the magic of Yakshagana Tenkutittu style — a night-long performance depicting stories from the Mahabharata. Featuring master performer Gururaj Shetty's troupe from Udupi.",
            date = "2026-05-20",
            time = "8:00 PM onwards (all night)",
            venue = "Rajmahal Grounds, Udupi",
            district = "Udupi",
            latitude = 13.3409,
            longitude = 74.7421,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6d/Yakshagana_performance.jpg/800px-Yakshagana_performance.jpg",
            organizer = "Karnataka Yakshagana Academy",
            contactPhone = "+91 9741234567",
            isFree = true,
            capacity = 500,
            registeredCount = 312,
            instructorName = "Gururaj Shetty",
            duration = "8 hours"
        ),
        KalaEvent(
            id = "event_002",
            title = "Channapatna Toy Making Workshop",
            artForm = "Channapatna Toys",
            type = EventType.WORKSHOP,
            description = "Learn the art of making traditional Channapatna toys from master craftsman Ravi Kumar. This 2-day workshop covers wood turning, vegetable dye coloring, and lacquerware finishing techniques.",
            date = "2026-05-25",
            time = "10:00 AM – 5:00 PM",
            venue = "Channapatna Craft Center, Ramanagara",
            district = "Ramanagara",
            latitude = 12.6520,
            longitude = 77.2090,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/68/Channapatna-toys.jpg/800px-Channapatna-toys.jpg",
            organizer = "Karnataka Handicrafts Development Corporation",
            contactPhone = "+91 9876543210",
            isFree = false,
            price = 1500.0,
            capacity = 20,
            registeredCount = 14,
            instructorName = "Ravi Kumar",
            duration = "2 days"
        ),
        KalaEvent(
            id = "event_003",
            title = "Dollu Kunitha Dance Festival",
            artForm = "Dollu Kunitha",
            type = EventType.FESTIVAL,
            description = "Watch 5 Dollu Kunitha troupes from across Karnataka perform their powerful drum dances. A celebration of the Kuruba community's cultural heritage featuring synchronized beats and acrobatic formations.",
            date = "2026-06-01",
            time = "6:00 PM – 10:00 PM",
            venue = "Tumkur Cultural Grounds",
            district = "Tumkur",
            latitude = 13.3379,
            longitude = 77.1173,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d4/Dollu_Kunitha.jpg/800px-Dollu_Kunitha.jpg",
            organizer = "Tumkur District Cultural Department",
            contactPhone = "+91 9632145678",
            isFree = true,
            capacity = 1000,
            registeredCount = 650,
            instructorName = "Basavaiah Gowda",
            duration = "4 hours"
        ),
        KalaEvent(
            id = "event_004",
            title = "Bidriware Inlay Craft Workshop",
            artForm = "Bidriware",
            type = EventType.WORKSHOP,
            description = "Hands-on workshop to learn the unique silver inlay technique of Bidriware. Master craftsman Mohammed Yunus will guide you through casting, engraving, and silver inlay processes.",
            date = "2026-06-08",
            time = "9:00 AM – 4:00 PM",
            venue = "Bidar Craft Museum",
            district = "Bidar",
            latitude = 17.9159,
            longitude = 77.5199,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7c/Bidriware.jpg/800px-Bidriware.jpg",
            organizer = "Bidar Crafts Association",
            contactPhone = "+91 9901234567",
            isFree = false,
            price = 2000.0,
            capacity = 15,
            registeredCount = 8,
            instructorName = "Mohammed Yunus",
            duration = "1 day"
        ),
        KalaEvent(
            id = "event_005",
            title = "Mysore Painting Masterclass",
            artForm = "Mysore Painting",
            type = EventType.WORKSHOP,
            description = "Learn classical Mysore painting techniques including gesso work, gold leaf application, and natural pigment preparation from award-winning artist Kavitha Devi. Suitable for all experience levels.",
            date = "2026-06-15",
            time = "10:00 AM – 6:00 PM",
            venue = "Karnataka Chitrakala Parishath, Bengaluru",
            district = "Bengaluru Urban",
            latitude = 12.9914,
            longitude = 77.5779,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2a/Mysore_painting.jpg/800px-Mysore_painting.jpg",
            organizer = "Karnataka Chitrakala Parishath",
            contactPhone = "+91 9845678901",
            isFree = false,
            price = 2500.0,
            capacity = 25,
            registeredCount = 20,
            instructorName = "Kavitha Devi",
            duration = "3 days"
        ),
        KalaEvent(
            id = "event_006",
            title = "Hampi Utsav – Folk Arts Celebration",
            artForm = "Multiple Art Forms",
            type = EventType.FESTIVAL,
            description = "Annual Hampi Utsav featuring Karnataka's finest folk and classical performances — Yakshagana, Dollu Kunitha, Veeragase, and classical Bharatanatyam — against the backdrop of UNESCO World Heritage Hampi ruins.",
            date = "2026-06-20",
            time = "5:00 PM – 11:00 PM",
            venue = "Hampi Ruins Grounds, Vijayanagara",
            district = "Vijayanagara",
            latitude = 15.3350,
            longitude = 76.4600,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/23/Hampi.jpg/800px-Hampi.jpg",
            organizer = "Karnataka Tourism & Cultural Department",
            contactPhone = "+91 8022234567",
            isFree = false,
            price = 200.0,
            capacity = 2000,
            registeredCount = 1800,
            duration = "6 hours"
        ),
        KalaEvent(
            id = "event_007",
            title = "Ilkal Weaving – Guru Shishya Workshop",
            artForm = "Ilkal Saree",
            type = EventType.WORKSHOP,
            description = "Traditional Guru-Shishya (teacher-student) format workshop with master weaver Sridevi Rao. Learn the distinctive Kashti joining technique and Tope Teni pallu weaving. 5-day intensive.",
            date = "2026-07-01",
            time = "8:00 AM – 5:00 PM",
            venue = "Ilkal Weavers Cooperative, Bagalkot",
            district = "Bagalkot",
            latitude = 16.0600,
            longitude = 76.1200,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4a/Ilkal_saree.jpg/800px-Ilkal_saree.jpg",
            organizer = "Karnataka Handloom Development Corporation",
            contactPhone = "+91 9845123456",
            isFree = false,
            price = 5000.0,
            capacity = 10,
            registeredCount = 6,
            instructorName = "Sridevi Rao",
            duration = "5 days"
        )
    )

    fun getEventById(id: String): KalaEvent? = getAllEvents().find { it.id == id }

    fun getEventsByType(type: EventType): List<KalaEvent> =
        getAllEvents().filter { it.type == type }

    fun searchEvents(query: String): List<KalaEvent> {
        val lower = query.lowercase()
        return getAllEvents().filter {
            it.title.lowercase().contains(lower) ||
                    it.artForm.lowercase().contains(lower) ||
                    it.district.lowercase().contains(lower) ||
                    it.venue.lowercase().contains(lower)
        }
    }
}
