# 🎭 Karunada Kala — ಕರ್ನಾಟಕದ ಹೆಮ್ಮೆ
### Karnataka's Cultural Discovery & Preservation Platform
**MindMatrix VTU Internship Program · Project Title: 90**

---

## 📋 Project Overview

**Karunada Kala** is an Android application built with Kotlin that serves as a cultural discovery and preservation platform for Karnataka's rich art heritage. It is a "Directory of Pride" — connecting learners, enthusiasts, and tourists with authentic artisans, workshops, and performances across Karnataka.

### Core Features
| Feature | Description |
|---|---|
| 🎨 **Art Form Explorer** | Catalog of Karnataka's unique arts with history, descriptions, and YouTube video links |
| 🗺️ **Artisan Map** | Google Maps integration to locate authentic artisans and workshops across Karnataka |
| 📅 **Event Feed** | Upcoming Yakshagana performances, Dollu Kunitha festivals, and Guru-Shishya workshops |
| 📝 **Workshop Sign-Up** | Registration form integrated with Firebase Firestore |
| 👤 **Artisan Profiles** | Tap-to-Call, Get Directions, and Workshop Sign-Up per artisan |

---

## 🏗️ Project Structure

```
KarunadaKala/
├── app/
│   ├── src/main/
│   │   ├── java/com/karunadakala/
│   │   │   ├── data/
│   │   │   │   ├── model/          # Data classes: ArtForm, Artisan, KalaEvent, WorkshopRegistration
│   │   │   │   ├── repository/     # Local seed data: ArtFormRepository, ArtisanRepository, EventRepository
│   │   │   │   └── firebase/       # FirebaseRepository — Firestore read/write
│   │   │   └── ui/
│   │   │       ├── splash/         # SplashActivity (Karnataka flag + animations)
│   │   │       ├── MainActivity    # BottomNavigationView host
│   │   │       ├── catalog/        # Art Form Explorer — Fragment + Adapter + Detail
│   │   │       ├── map/            # Artisan Map — Google Maps Fragment
│   │   │       ├── events/         # Event Feed — Fragment + Adapter
│   │   │       ├── workshop/       # Workshop Sign-Up Form
│   │   │       ├── artisan/        # Artisan Detail — Profile + Call + Directions
│   │   │       └── profile/        # User Profile (Firebase Auth ready)
│   │   └── res/
│   │       ├── layout/             # All XML layouts
│   │       ├── drawable/           # Vector icons, backgrounds, Karnataka flag
│   │       ├── values/             # colors.xml, themes.xml, strings.xml, dimens.xml
│   │       ├── navigation/         # nav_graph.xml
│   │       ├── font/               # Poppins font family (add TTF files here)
│   │       ├── anim/               # Slide/fade animations
│   │       ├── menu/               # Bottom navigation menu
│   │       └── raw/                # map_style_karnataka.json
├── build.gradle                    # App-level dependencies
├── build.gradle (project)          # Project-level plugins
└── settings.gradle
```

---

## 🚀 Setup Instructions

### Prerequisites
- **Android Studio** Hedgehog (2023.1.1) or newer
- **JDK 17** (bundled with Android Studio)
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

---

### Step 1 — Clone / Open in Android Studio

1. Open **Android Studio** → **Open an Existing Project**
2. Navigate to the `KarunadaKala/` folder
3. Wait for Gradle sync to complete

---

### Step 2 — Add Poppins Fonts

1. Go to [Google Fonts – Poppins](https://fonts.google.com/specimen/Poppins)
2. Download the font family
3. Place these files in `app/src/main/res/font/`:
   - `poppins_regular.ttf` ← Poppins-Regular.ttf
   - `poppins_semibold.ttf` ← Poppins-SemiBold.ttf
   - `poppins_bold.ttf` ← Poppins-Bold.ttf

> **Alternative:** Use the Downloadable Fonts API. In Android Studio: `res/font` → Right-click → **New → Font resource file** → Search "Poppins"

---

### Step 3 — Get a Google Maps API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project (e.g., "KarunadaKala")
3. Enable **Maps SDK for Android**
4. Create an **API Key** (restrict it to your app's SHA-1 fingerprint for security)
5. Open `AndroidManifest.xml` and replace:
   ```xml
   android:value="AIzaSyCku3YZT6fZUilURBiFdB-tti1RQ12mqkw"
   ```
   with your actual API key.

---

### Step 4 — Firebase Setup (for Workshop Registration & Community Events)

#### 4a. Create Firebase Project
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Click **Add project** → Name it "KarunadaKala"
3. Enable **Google Analytics** (optional)
4. Click **Create Project**

#### 4b. Add Android App to Firebase
1. In Firebase Console → **Project Overview** → **Add app** → Android icon
2. **Android package name**: `com.karunadakala`
3. **App nickname**: Karunada Kala
4. **Debug signing certificate SHA-1**:
   ```bash
   # In Android Studio terminal:
   ./gradlew signingReport
   ```
   Copy the **SHA1** from the `debug` variant
5. Click **Register App**
6. **Download `google-services.json`**
7. Place it in the **`app/`** folder (same level as `app/build.gradle`)

#### 4c. Enable Firestore
1. In Firebase Console → **Firestore Database** → **Create Database**
2. Start in **Test Mode** (for development):
   ```
   rules_version = '2';
   service cloud.firestore {
     match /databases/{database}/documents {
       match /{document=**} {
         allow read, write: if true;
       }
     }
   }
   ```
3. Choose a Firestore location (e.g., `asia-south1` for India)

#### 4d. Firestore Collections Structure
```
Firestore Database
├── events/                     ← Community-submitted events
│   └── {eventId}/
│       ├── title: String
│       ├── artForm: String
│       ├── type: String        (PERFORMANCE / WORKSHOP / FESTIVAL)
│       ├── date: String        (yyyy-MM-dd)
│       ├── time: String
│       ├── venue: String
│       ├── district: String
│       ├── latitude: Double
│       ├── longitude: Double
│       ├── imageUrl: String
│       ├── organizer: String
│       ├── contactPhone: String
│       ├── isFree: Boolean
│       └── price: Double
│
├── registrations/              ← Workshop sign-up submissions
│   └── {registrationId}/
│       ├── eventId: String
│       ├── eventName: String
│       ├── fullName: String
│       ├── email: String
│       ├── phone: String
│       ├── experienceLevel: String
│       ├── message: String
│       └── timestamp: Long
│
└── community_events/           ← User-contributed events (moderated)
    └── {eventId}/
        └── ... (same as events)
```

---

### Step 5 — Add SafeArgs Plugin (Recommended)

For type-safe Navigation, add to **project `build.gradle`**:
```groovy
id 'androidx.navigation.safeargs.kotlin' version '2.7.6' apply false
```

And to **app `build.gradle`**:
```groovy
id 'androidx.navigation.safeargs.kotlin'
```

Then delete the manual `*Directions.kt` and `*Args.kt` files — they will be auto-generated.

---

### Step 6 — Build and Run

1. Connect an Android device (API 24+) or launch an emulator
2. Click **Run ▶** in Android Studio
3. The app will build, install, and launch with the Karnataka Flag splash screen

---

## 🎨 Design System

### Colors — Karnataka Flag Theme
| Name | Hex | Usage |
|---|---|---|
| `karnataka_yellow` | `#F5C518` | Primary accent, app name, selected chips |
| `karnataka_red` | `#C0392B` | App bar, buttons, category labels |
| `bg_primary` | `#FFFAF0` | Screen background |
| `bg_surface` | `#FFF5E1` | Section backgrounds |
| `text_primary` | `#1A0A00` | Headings |
| `text_secondary` | `#6B4226` | Body text |

### Typography — Poppins
| Weight | File | Usage |
|---|---|---|
| Regular (400) | `poppins_regular` | Body, descriptions |
| SemiBold (600) | `poppins_semibold` | Labels, subtitles |
| Bold (700) | `poppins_bold` | App name, headings |

---

## 🏺 Karnataka Art Forms Covered

| Art Form | Category | District |
|---|---|---|
| **Yakshagana** | Performing Art | Udupi, Dakshina Kannada |
| **Dollu Kunitha** | Folk Dance | Tumkur, Hassan |
| **Channapatna Toys** | Handicraft (GI Tagged) | Ramanagara |
| **Kinnala Toys** | Handicraft (GI Tagged) | Koppal |
| **Mysore Painting** | Classical Painting | Mysuru |
| **Ilkal Saree** | Textile (GI Tagged) | Bagalkot |
| **Veeragase** | Folk Dance | Statewide |
| **Bidriware** | Metal Handicraft (GI Tagged) | Bidar |

---

## 🗺️ Map — Pin Color Legend
| Color | Type |
|---|---|
| 🔴 Red Pin | Workshop venue |
| 🟡 Yellow Pin | Performance / event |
| 🟠 Orange Pin | Individual artisan |

---

## 📱 Screens

```
Splash Screen          → Karnataka Flag + animated app name
  └── MainActivity
        ├── [Tab 1] Art Form Explorer  → Detail Page
        ├── [Tab 2] Artisan Map        → Artisan Profile → Workshop Signup
        ├── [Tab 3] Event Feed         → Workshop Signup
        └── [Tab 4] Profile
```

---

## 🔧 Technical Implementation

### Architecture
- **Single Activity** with Navigation Component + Fragment back stack
- **Repository Pattern** — local seed data + Firebase fallback
- **ViewBinding** — type-safe view access in all fragments
- **Coroutines** — async Firebase operations
- **ListAdapter + DiffUtil** — efficient RecyclerView updates

### Libraries Used
| Library | Purpose |
|---|---|
| Navigation Component | Fragment navigation + back stack |
| Glide 4.16 | Image loading with cross-fade transitions |
| Firebase Firestore | Cloud data storage |
| Firebase Auth | User authentication (ready, not wired) |
| Google Maps SDK | Artisan location pins + custom map style |
| Material Components 1.11 | Cards, chips, bottom nav, text inputs |
| ExoPlayer / Media3 | Video playback (wired to YouTube links) |
| Coroutines | Async Firestore calls |

---

## 🔑 Key Files Reference

| File | Purpose |
|---|---|
| `ArtFormRepository.kt` | 8 Karnataka art forms with full descriptions |
| `ArtisanRepository.kt` | 7 artisans with coordinates, ratings, contact |
| `EventRepository.kt` | 7 upcoming events with dates and pricing |
| `FirebaseRepository.kt` | Firestore read/write with error handling |
| `map_style_karnataka.json` | Warm Karnataka-toned Google Maps style |
| `karnataka_flag.xml` | Authentic Karnataka flag vector drawable |
| `SplashActivity.kt` | Animated splash with flag + sequential animations |

---

## 🌱 Impact Goals

- **Cultural Sovereignty** — Preserving Karnataka's unique identity in a globalized world
- **Creative Economy** — Direct market access for rural artisans
- **Cultural Tourism** — Promoting "village visits to learn arts"
- **Guru-Shishya Continuity** — Connecting apprentices with master artisans

---

## ✅ Success Criteria Checklist

- [x] Map shows different icons for Workshops vs Performances
- [x] Artisan Profile has "Call Artisan" (Tap to Call) feature
- [x] UI uses yellow and red colors of the Karnataka flag tastefully
- [x] Art Form Explorer catalog with videos
- [x] Workshop Sign-Up form integrated with Firebase
- [x] Event Feed with filter chips
- [x] Authentic Karnataka flag on splash screen
- [x] Guru-Shishya workshop registration flow

---

## 📌 Known Issues & Notes

1. **Font files not included** — Download Poppins TTF from Google Fonts (Step 2)
2. **`google-services.json` not included** — Create your own Firebase project (Step 4)
3. **Google Maps API key** — Replace placeholder in `AndroidManifest.xml` (Step 3)
4. **Image URLs** — Currently use Wikipedia Commons URLs; replace with your own hosted images for production
5. **SafeArgs** — Manual direction/args classes provided; enable the plugin for auto-generation

---

## 👨‍💻 Developer Notes

- All seed data is in the `data/repository/` classes — easy to extend
- Firebase is ready but gracefully degrades — the app works fully offline with local data
- The `FirebaseRepository.kt` has a `seedEventsToFirestore()` method to populate Firestore from local data

---

*Built with ❤️ for Karnataka · MindMatrix VTU Internship 2026*
#   K a r u m a d a - K a l a - S o u r c e  
 #   K a r u m a d a - K a l a - S o u r c e  
 #   K a r u n a d a K a l a  
 