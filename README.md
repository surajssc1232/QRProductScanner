# QR Product Scanner

A modern Android application for scanning QR codes and verifying products with location-based authentication.

## Features

- **QR Code Scanning**: Uses ZXing library for fast and accurate QR code scanning
- **Location Integration**: Fetches device location for enhanced verification
- **API Integration**: Connects to product verification API with real-time validation
- **Product Details**: Displays comprehensive product information including images
- **Scan History**: Local database storage with Room for offline access
- **MVVM Architecture**: Clean, maintainable code structure
- **Material Design 3**: Modern and intuitive user interface
- **Permission Handling**: Seamless camera and location permission management

## Architecture

The app follows MVVM (Model-View-ViewModel) pattern with Clean Architecture principles:

```
├── data/
│   ├── local/          # Room database components
│   ├── model/          # Data models and entities
│   ├── remote/         # Network API interfaces
│   └── repository/     # Data repository layer
├── ui/
│   ├── scanner/        # QR scanning functionality
│   ├── product/        # Product details display
│   ├── history/        # Scan history management
│   └── MainActivity    # Main navigation container
└── utils/              # Utility classes (LocationHelper)
```

## API Integration

**Endpoint**: `https://newdemo.onspotsolutions.com/api/v1/consumers/verify_qr_code`

**Parameters**:
- `phone_number`: User's phone number
- `qr_code`: Scanned QR code value
- `latitude`: Device latitude (optional)
- `longitude`: Device longitude (optional)

## Technologies Used

- **Kotlin**: Primary programming language
- **Android Jetpack**: Navigation, ViewModel, LiveData, Room
- **ZXing**: QR code scanning library
- **Retrofit**: HTTP client for API communication
- **Glide**: Image loading and caching
- **Material Design 3**: UI components and theming
- **Coroutines**: Asynchronous programming
- **EasyPermissions**: Runtime permission handling

## Setup Instructions

1. **Clone and Build**:
   ```bash
   chmod +x setup.sh
   ./setup.sh
   ```

2. **Run the Application**:
   ```bash
   ./gradlew installDebug
   ```

3. **Testing**:
   - Use QR Code: `POCEV2K83QNG`
   - Phone Number: `9320653961`

## Permissions Required

- **Camera**: For QR code scanning
- **Location**: For enhanced product verification
- **Internet**: For API communication

## Minimum Requirements

- **Android API Level**: 21 (Android 5.0)
- **Target SDK**: 34
- **Kotlin Version**: 1.9.0

## Project Structure

```
QRProductScannerNew/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/qrproductscanner/
│   │   │   ├── data/
│   │   │   ├── ui/
│   │   │   └── utils/
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   ├── menu/
│   │   │   ├── navigation/
│   │   │   └── values/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Key Features Implemented

### QR Scanning
- Camera-based scanning with ZXing
- Manual entry option for accessibility
- Real-time scan result processing

### Location Services
- GPS/Network location fetching
- Permission handling with user-friendly dialogs
- Graceful fallback when location is unavailable

### API Integration
- RESTful API communication with Retrofit
- Comprehensive error handling
- Network state management

### Local Storage
- Room database for scan history
- Offline data access
- Data persistence across app sessions

### User Experience
- Intuitive navigation with bottom tabs
- Loading states and progress indicators
- Detailed product information display
- History management with clear options

## Testing the App

1. **Scan Feature**: Use camera to scan QR codes or manual entry
2. **API Testing**: Use provided Postman collection
3. **History**: View all scan attempts with timestamps and results
4. **Product Details**: Complete product information display

This implementation fulfills all requirements from the Android Developer Test with modern Android development practices and user-centric design.
