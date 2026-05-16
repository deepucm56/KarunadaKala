# 🎭 Karunada Kala
### *Android App Development using GenAI (Cultural Heritage Platform)*

> **A digital cultural heritage platform for Karnataka** — preserving traditional art forms, connecting users with artisans, showcasing events, and promoting cultural awareness through an interactive Android application.

---

## 📋 Problem Statement

Karnataka has a rich cultural heritage including traditional art forms, handicrafts, folk performances, historical monuments, and festivals. However, this information is scattered across different sources, making it difficult for users, especially younger generations and tourists, to access and learn about Karnataka’s traditions in one place.

**Karunada Kala** solves this problem by providing a centralized digital platform that preserves, promotes, and showcases Karnataka’s cultural identity through a simple and engaging Android application.

---

## 🎯 Vision

Karunada Kala is a **digital cultural companion** designed with the goal of:

- ✅ Preserving Karnataka’s traditional art and cultural heritage
- ✅ Providing educational access to cultural information
- ✅ Connecting users with artisan locations and craft clusters
- ✅ Promoting cultural workshops, performances, and festivals
- ✅ Enhancing learning with AI-generated cultural insights

---

## 📱 App Features & User Flow

| Feature | Description |
|--------|-------------|
| 🎨 **Cultural Catalog** | Browse Karnataka’s traditional art forms, handicrafts, folk dances, and heritage content |
| 🗺️ **Artisan Map** | Explore artisan clusters and cultural craft locations using Google Maps |
| 📅 **Event Feed** | View upcoming workshops, cultural performances, and festivals |
| 👤 **User Profile** | Manage profile details, saved artisans, and workshop registrations |
| 🤖 **AI Information** | AI-generated cultural summaries and educational explanations |
| 🔍 **Search Feature** | Quickly search art forms, cultural topics, and events |

---

## 🛠️ Technical Implementation

### Architecture
- **Pattern:** MVVM Architecture
- **Dependency Injection:** Hilt
- **Navigation:** Jetpack Navigation / Compose Navigation
- **Backend:** Firebase Services
- **Maps Integration:** Google Maps API

---

## 📂 Project Structure

```bash
app/
├── data/
│   ├── model/           # Data models
│   ├── repository/      # Repository layer
│   └── remote/          # Firebase/API services
│
├── di/                  # Dependency Injection (Hilt)
│
├── navigation/          # App navigation
│
├── ui/
│   ├── catalog/         # Cultural Catalog screens
│   ├── map/             # Artisan Map module
│   ├── events/          # Event Feed screens
│   ├── profile/         # User Profile screens
│   └── components/      # Reusable UI components
│
├── viewmodels/          # ViewModel classes
│
└── MainActivity.kt      # Entry point
````

---

## 🔧 Libraries & Tools

| Purpose              | Library / Tool        |
| -------------------- | --------------------- |
| UI Development       | Jetpack Compose / XML |
| Programming Language | Kotlin                |
| Dependency Injection | Hilt                  |
| Backend Services     | Firebase              |
| Database             | Firestore             |
| Maps                 | Google Maps API       |
| AI Features          | OpenAI / GenAI APIs   |
| IDE                  | Android Studio        |

---

## ✅ Success Criteria

* [x] Users can browse cultural heritage content
* [x] Artisan locations are displayed on maps
* [x] Event information is accessible
* [x] Profile management works correctly
* [x] Search functionality improves usability
* [x] AI-generated cultural insights are integrated
* [x] Responsive and user-friendly UI

---

## 🌍 Impact Goals

| Goal                         | Description                                           |
| ---------------------------- | ----------------------------------------------------- |
| 🎭 **Cultural Preservation** | Digitally preserve Karnataka’s traditional heritage   |
| 📚 **Educational Awareness** | Help users learn about Karnataka’s art and history    |
| 🧑‍🎨 **Artisan Support**    | Promote local artisans and craft communities          |
| 🏛️ **Tourism Promotion**    | Encourage cultural tourism through heritage discovery |

---

## 🚀 Getting Started

### Prerequisites

* Android Studio Hedgehog or later
* Android SDK 26+
* Kotlin support
* Firebase Project Setup
* Google Maps API Key

---

### Setup

```bash
# Clone the repository
git clone https://github.com/your-username/karunada-kala.git

# Open in Android Studio
# Sync Gradle dependencies
# Add Firebase config (google-services.json)
# Add Google Maps API key
# Run on emulator / physical device
```

---

## ▶️ Build

```bash
./gradlew assembleDebug
```

---

## 📸 Screenshots

### Cultural Catalog

Browse traditional art forms and cultural content.

### Artisan Map

Explore craft clusters and artisan locations.

### Event Feed

View performances, workshops, and festivals.

### User Profile

Manage account and saved items.

---

## 🤝 Contributing

Contributions are welcome!
Please open an issue first to discuss major changes.

---

## 📄 License

This project is developed as part of an academic Android App Development using GenAI initiative.

---

<div align="center">
  <sub>Built with ❤️ for Karnataka’s Cultural Heritage Preservation</sub>
</div>

