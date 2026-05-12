# Sante-Price Index

This repository contains the source code for the Sante-Price Index Android application.

## Firestore Schema (FR-14 & NFR-13)

The application uses Firebase Firestore for real-time data synchronization. The database consists of a single root collection containing all commodity data.

**Collection Name:** `vegetables`

### Document Structure (`Vegetable` Model)

Each document in the `vegetables` collection represents a single commodity and follows this exact schema:

| Field | Type | Description |
| :--- | :--- | :--- |
| `id` | String | Unique identifier (e.g., "1", "2"). Also used as the Document ID. |
| `name` | String | Display name of the commodity (e.g., "Tomato"). |
| `emoji` | String | Unicode emoji representation of the commodity (e.g., "🍅"). Kept as fallback. |
| `price` | Integer | The current Mandi wholesale price per kg in Rupees (₹). |
| `trend` | String | The 7-day price trend direction. Must be one of: `"UP"`, `"DOWN"`, or `"STABLE"`. |
| `percentChange` | Integer | The percentage change in price over the last 7 days. |
| `category` | String | Classification of the commodity (e.g., `"vegetable"` or `"fruit"`). |
| `imageUrl` | String | URL to a real image of the commodity to be displayed instead of an emoji. |

### Initialization

The app includes an automatic seeding mechanism (`seedDatabaseIfNeeded()` in `VegetableRepositoryImpl`). Upon the first launch, if the `vegetables` collection is empty, it will automatically populate Firestore with 38 default items and their mock data to ensure immediate functionality for reviewers.

### Offline Capabilities (FR-15)

The app's Firestore listener explicitly checks `snapshot.metadata.isFromCache`. If true, the app surfaces an "Offline Mode" banner to the user, fulfilling the requirement for graceful error handling and offline caching.
