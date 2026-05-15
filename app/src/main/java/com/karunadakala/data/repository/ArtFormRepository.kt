package com.karunadakala.data.repository

import com.karunadakala.R
import com.karunadakala.data.model.ArtForm
import com.karunadakala.data.model.ArtFormCategory

object ArtFormRepository {

    fun getAllArtForms(): List<ArtForm> = listOf(
        ArtForm(
            id = "yakshagana",
            name = "Yakshagana",
            kannada_name = "ಯಕ್ಷಗಾನ",
            category = ArtFormCategory.PERFORMING_ART,
            shortDescription = "A traditional theater form that combines dance, music, dialogue, costume, make-up, and stage techniques with a unique style and technique.",
            fullDescription = "Yakshagana is a traditional theatre form of Karnataka, primarily from the coastal districts. It is a rare combination of dance, music, song, scholarly dialogues and colourful costumes. The word means 'celestial music'. The performance is usually a night-long event after the winter crop harvest. Elaborately adorned performers dance to the beat of drums in open-air theatres — usually by the paddy fields. Traditionally, men portray all roles, including female ones. A typical troupe consists of 15 to 20 actors and a Bhagavatha — the master of ceremonies and main storyteller. Award-winning performers include Keremane Shambhu Hegde and Chittani Ramachandra Hegde.",
            origin = "Coastal Karnataka (Tulu Nadu)",
            region = "Udupi, Dakshina Kannada, Uttara Kannada",
            history = "Yakshagana evolved over several centuries and has roots dating back to the Vijayanagara Empire period. The Yakshagana Kendra in Udupi teaches this art form to all ages.",
            significance = "UNESCO recognized intangible cultural heritage. One of India's most distinctive theatrical traditions combining mythology, performance and community culture.",
            imageUrl = "https://images.unsplash.com/photo-1514222139-b57cbb8ce073?auto=format&fit=crop&q=80&w=800",
            imageResId = R.drawable.yakshagana,
            videoUrl = "https://youtube.com/shorts/NN1lXm4oI-E?si=lXKbFfQum6RJw4rF",
            tags = listOf("Theater", "Dance", "Music", "Coastal", "Night Performance"),
            featuredArtists = listOf("Keremane Shambhu Hegde", "Chittani Ramachandra Hegde"),
            isUnescoRecognized = true
        ),
        ArtForm(
            id = "dollu_kunitha",
            name = "Dollu Kunitha",
            kannada_name = "ಡೊಳ್ಳು ಕುಣಿತ",
            category = ArtFormCategory.FOLK_DANCE,
            shortDescription = "A major popular drum dance of Karnataka. Accompanied by singing, it provides both spectacular variety and complexity.",
            fullDescription = "Dollu Kunitha is one of the most popular and energetic folk dances of Karnataka. Performed primarily by the Kuruba Gowda community (shepherd community), this vigorous group dance is characterized by synchronized movements and the beating of the Dollu drum. The group consists of about 16 dancers, each wearing a drum and playing different rhythms while dancing. The beat is directed by a leader with cymbals in the center. Slow and fast rhythms alternate, and the group weaves a varied pattern. It is performed to honour the deity Beereshwara and is a major attraction at religious festivals.",
            origin = "Mysore Region, Karnataka",
            region = "Hassan, Tumkur, Bangalore Rural, Mandya, Chitradurga",
            history = "A ritual dance of the Kuruba Gowda community performed for centuries at religious events and harvest festivals. The large percussion instrument is made from the wheels of a bullock cart, wrapped with buffalo hides called 'Jaggahalige'.",
            significance = "Preserving the unique cultural identity of the Kuruba shepherd community. The synchronized drum patterns are considered among the most complex in Indian folk traditions.",
            imageUrl = "https://images.unsplash.com/photo-1545128485-c400e7702796?auto=format&fit=crop&q=80&w=800",
            imageResId = R.drawable.dollukunitha,
            videoUrl = "https://www.youtube.com/watch?v=F07jUo7Y6y0",
            tags = listOf("Drum Dance", "Folk", "Kuruba", "Ritual", "Festival"),
            featuredArtists = listOf("Dodda Basavaiah Gowda", "Mariyappa Gowda")
        ),
        ArtForm(
            id = "channapatna_toys",
            name = "Channapatna Toys",
            kannada_name = "ಚನ್ನಪಟ್ಟಣ ಗೊಂಬೆಗಳು",
            category = ArtFormCategory.HANDICRAFT,
            shortDescription = "GI-tagged wooden toys from Channapatna using ivory wood, vegetable dyes, and traditional lacquerware techniques promoted by Tipu Sultan.",
            fullDescription = "Channapatna toys are a particular form of wooden toys and dolls manufactured in Channapatna town, Ramanagara district. This traditional craft is protected as a Geographical Indication (GI) under the World Trade Organization. Tipu Sultan promoted this craft during his reign. The toys are made using ivory-wood (Aale mara) and colored with vegetable dyes, making them safe for children. The craft involves procuring wood, seasoning, cutting into shapes, pruning and carving, applying colors, and finally polishing. As of 2011, about 254 home manufacturing units and 50 small factories were engaged in this craft.",
            origin = "Channapatna, Ramanagara District",
            region = "Ramanagara, near Bengaluru",
            history = "Promoted by Tipu Sultan in the 18th century. The craft has been revived by social enterprises and now produces modern designs alongside traditional toys.",
            significance = "GI-tagged craft recognized by WTO. Provides livelihood for hundreds of artisan families. Karnataka Handicrafts Development Corporation (KHDC) supports marketing.",
            imageUrl = "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?auto=format&fit=crop&q=80&w=800",
            imageResId = R.drawable.channapatnatoys,
            videoUrl = "https://www.youtube.com/watch?v=P_Yw8vV0_Z8",
            tags = listOf("GI Tagged", "Wooden Toys", "Handicraft", "WTO Recognized"),
            giTagged = true,
            featuredArtists = listOf("Ravi Kumar", "Lakshmi Devi")
        ),
        ArtForm(
            id = "kinnala_toys",
            name = "Kinnala Toys",
            kannada_name = "ಕಿನ್ನಾಳ ಗೊಂಬೆಗಳು",
            category = ArtFormCategory.HANDICRAFT,
            shortDescription = "Hailing from the town of Kinhal, these toys are world-renowned for their intricate carvings and vibrant liquid-gold paint.",
            fullDescription = "Kinhal toys, also known as Kinnala toys, come from the village of Kinhal in Koppal district. These are wooden crafts famous for their bright colors and distinctive style. The toys are made from soft wood, painted in vivid reds, greens, and yellows with intricate patterns. The gold paint effect gives them a unique liquid-gold appearance. Artisans use natural colors and traditional tools passed down through generations. These toys depict Hindu gods, animals, and folk characters.",
            origin = "Kinhal, Koppal District",
            region = "North Karnataka",
            history = "Centuries-old craft tradition from North Karnataka. The artisans have maintained their unique style through oral transmission of skills.",
            significance = "GI-tagged handicraft. Represents the unique artistic tradition of North Karnataka. Provides sustainable livelihood to artisan families.",
            imageUrl = "https://images.unsplash.com/photo-1533038590840-1cde6e668a91?auto=format&fit=crop&q=80&w=800",
            imageResId = R.drawable.kunaltoys,
            videoUrl = "https://www.youtube.com/watch?v=0_uF5X0-44U",
            tags = listOf("Handicraft", "GI Tagged", "North Karnataka", "Wood Craft"),
            giTagged = true
        ),
        ArtForm(
            id = "mysore_painting",
            name = "Mysore Painting",
            kannada_name = "ಮೈಸೂರು ಚಿತ್ರಕಲೆ",
            category = ArtFormCategory.PAINTING,
            shortDescription = "Classical South Indian painting style from the Vijayanagara Empire period, known for intricate detailing and gold leaf work.",
            fullDescription = "Mysore Painting is an important classical South Indian painting style from Karnataka. Evolved during the Vijayanagara Empire period, it is known for its intricate detailing, muted colours, and Hindu mythological themes. The distinctive feature is the gesso work — layers of zinc white and Arabic gum creating a three-dimensional effect, then covered in gold foil. The paintings typically depict Hindu deities and scenes from epics. Karnataka Chitrakala Parishath in Bangalore and Daria Daulat Bagh in Srirangapatna display the finest examples.",
            origin = "Mysore, Karnataka",
            region = "Mysore, Bangalore",
            history = "Patronized by Wodeyar kings. King Krishnaraja Wadiyar III patronised famous painters including Sundarayya, Tanjavur Kondayya and Alasinrayya.",
            significance = "One of the finest classical painting traditions of South India. UNESCO recognized art form preserving mythological narratives through visual art.",
            imageUrl = "https://images.unsplash.com/photo-1578301978693-85fa9c0320b9?auto=format&fit=crop&q=80&w=800",
            videoUrl = "https://www.youtube.com/watch?v=8Vp-5Z6V8B4",
            tags = listOf("Painting", "Classical", "Gold Leaf", "Vijayanagara"),
            isUnescoRecognized = true
        ),
        ArtForm(
            id = "ilkal_saree",
            name = "Ilkal Saree",
            kannada_name = "ಇಳಕಲ್ ಸೀರೆ",
            category = ArtFormCategory.TEXTILE,
            shortDescription = "GI-tagged handloom saree from Ilkal, Bagalkot with distinctive 'Tope Teni' pallu and 'Chhikki Paras' body weaving.",
            fullDescription = "Ilkal sarees are handwoven sarees from Ilkal town in Bagalkot district. They are characterized by a distinctive contrast between the body and the pallu (end piece). The sarees are made using art silk or pure silk for the pallu and cotton for the body. The joining technique where the body and pallu are woven together is unique to Ilkal — called 'Kashti'. The 'Tope Teni' design in the pallu is the hallmark of an authentic Ilkal saree. These are GI-tagged products.",
            origin = "Ilkal, Bagalkot District",
            region = "North Karnataka",
            history = "A centuries-old weaving tradition. Ilkal weavers are predominantly from the Devanga and Momins communities. The craft has been passed through generations.",
            significance = "GI-tagged textile. The unique Kashti joining technique is found nowhere else in the world.",
            imageUrl = "https://images.unsplash.com/photo-1610030469983-98e550d6193c?auto=format&fit=crop&q=80&w=800",
            videoUrl = "https://www.youtube.com/watch?v=mE9t_yY0Ceg",
            tags = listOf("Textile", "GI Tagged", "Handloom", "Saree", "North Karnataka"),
            giTagged = true
        ),
        ArtForm(
            id = "veeragase",
            name = "Veeragase",
            kannada_name = "ವೀರಗಾಸೆ",
            category = ArtFormCategory.FOLK_DANCE,
            shortDescription = "A vigorous warrior dance of the Veerashaiva community performed to honor Lord Veerabhadra with sword and shield.",
            fullDescription = "Veeragase is a traditional folk dance of Karnataka performed by the Veerashaiva community. This vigorous dance is performed to honor Lord Veerabhadra, an avatar of Lord Shiva. Performers wear white dhotis, vibrant turbans, and carry swords and shields. The dance involves acrobatic movements, swift turns, and martial sequences. It is performed during Shivratri and other religious festivals. The powerful footwork and rhythmic drum beats create an electrifying atmosphere.",
            origin = "Karnataka (widespread)",
            region = "Across Karnataka",
            history = "An ancient martial dance tradition of the Veerashaiva community. Performances traditionally happen during Shivratri.",
            significance = "Preserving martial arts traditions and religious devotion through dance.",
            imageUrl = "https://images.unsplash.com/photo-1599707367072-cd6ada2bc375?auto=format&fit=crop&q=80&w=800",
            imageResId = R.drawable.veeragase,
            videoUrl = "https://www.youtube.com/watch?v=F_fI_j8iXp0",
            tags = listOf("Warrior Dance", "Folk", "Veerashaiva", "Religious", "Martial")
        ),
        ArtForm(
            id = "bidriware",
            name = "Bidriware",
            kannada_name = "ಬಿದ್ರಿ ಕಲೆ",
            category = ArtFormCategory.HANDICRAFT,
            shortDescription = "A unique metal handicraft of inlaid silverwork on blackened zinc-copper alloy, named after Bidar city.",
            fullDescription = "Bidriware is a metal handicraft from Bidar, Karnataka, dating back to the 14th century. The craft involves casting an alloy of zinc and copper into the desired shape, then engraving intricate patterns. Pure silver wire or sheet is then inlaid into these engravings. The piece is then treated with a special paste containing ammonium chloride which permanently blackens the alloy while leaving the silver bright. The striking contrast creates beautiful decorative pieces — vases, hookahs, trays, jewelry boxes and wall art.",
            origin = "Bidar, Karnataka",
            region = "Bidar, Hyderabad-Karnataka",
            history = "Developed during the reign of the Bahmani Sultanate in the 14th-15th century. The name derives from Bidar city.",
            significance = "GI-tagged craft. One of India's most distinctive metal art forms. Exported worldwide.",
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/7/7c/Bidriware.jpg",
            videoUrl = "https://www.youtube.com/watch?v=Z5r4k3B9-8Y",
            tags = listOf("Metal Craft", "GI Tagged", "Silver Inlay", "Bidar"),
            giTagged = true
        )
    )

    fun getArtFormById(id: String): ArtForm? = getAllArtForms().find { it.id == id }

    fun getArtFormsByCategory(category: ArtFormCategory): List<ArtForm> =
        getAllArtForms().filter { it.category == category }

    fun searchArtForms(query: String): List<ArtForm> {
        val lower = query.lowercase()
        return getAllArtForms().filter {
            it.name.lowercase().contains(lower) ||
                    it.region.lowercase().contains(lower) ||
                    it.tags.any { tag -> tag.lowercase().contains(lower) } ||
                    it.category.displayName.lowercase().contains(lower)
        }
    }
}
