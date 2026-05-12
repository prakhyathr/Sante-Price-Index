# 🥬 SantePrice Index

**Real-time Mandi Wholesale Price Tracking & Digital Signage Solution**

SantePrice Index is a modern Android application designed to bridge the gap between wholesale Mandi markets and retailers. Built with Jetpack Compose and Firebase, it provides a real-time, offline-capable dashboard for tracking vegetable and fruit prices, calculating margins, and creating digital signage for storefronts.

---

## 🚀 Key Features

*   **Real-time Price Watch:** Instant updates from Firebase Firestore with metadata tracking to identify live vs. cached data.
*   **Categorized Filtering:** Effortlessly switch between Vegetables and Fruits with high-performance filter chips.
*   **Immersive Slate Mode:** A dedicated "Digital Signage" mode that hides system bars and displays a distraction-free price board with a pre-calculated 20% profit margin (RRP).
*   **Dynamic Profit Calculator:** A built-in tool for vendors to calculate transport costs and desired profit margins on the fly.
*   **Offline-First Experience:** Full functionality even without an internet connection, featuring explicit UI feedback when using cached data.
*   **Visual Price Trends:** Integrated 7-day trend charts for every commodity to visualize market volatility.

---

## 🛠️ Tech Stack

*   **Language:** Kotlin
*   **UI Framework:** Jetpack Compose (Modern Declarative UI)
*   **Architecture:** MVVM (Model-View-ViewModel) with StateFlow and Coroutines
*   **Database:** Firebase Firestore (Real-time NoSQL)
*   **Image Loading:** Coil (Asynchronous network image loading with emoji fallback)
*   **Navigation:** Jetpack Navigation with custom screen transitions
*   **UI Polish:** Custom Shimmer skeleton loaders and immersive mode APIs

---

## ✨ UI/UX Highlights

*   **Shimmer Loading:** Custom-built shimmer effect for skeleton loading cards to provide a smooth data-fetching experience.
*   **Screen Transitions:** Native-feeling slide-in/out animations for navigation between Home, Price Watch, and Calculator.
*   **Pull-to-Refresh:** Seamless manual sync capability integrated into the Price Watch list.
*   **Immersive Design:** Utilization of `WindowInsetsController` for a true full-screen signage experience.

---

## 📊 Firestore Schema

The application uses a single collection named `vegetables`. Each document contains the following fields:

| Field | Type | Description |
| :--- | :--- | :--- |
| `id` | String | Unique identifier and Document ID. |
| `name` | String | Display name of the commodity. |
| `emoji` | String | Unicode fallback emoji. |
| `price` | Int | Current wholesale price (₹/kg). |
| `trend` | String | Trend direction (`UP`, `DOWN`, `STABLE`). |
| `percentChange`| Int | 7-day volatility percentage. |
| `category` | String | `fruit` or `vegetable`. |
| `imageUrl` | String | Network URL for real commodity images. |

---

## 🏁 Getting Started

### Prerequisites
*   Android Studio Ladybug or later.
*   A Firebase Project with Firestore enabled.
*   `google-services.json` placed in the `app/` directory.

### Installation
1. Clone the repository.
2. Connect your Firebase project and add the `google-services.json` file.
3. Build and run the app. 
4. **Auto-Seeding:** On the first launch, the app will automatically populate your Firestore database with 38 initial items if the collection is empty.

---

## 📄 License
This project is for educational/portfolio purposes as part of a professional internship.

---

