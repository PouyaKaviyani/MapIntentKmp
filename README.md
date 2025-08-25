# Map Intent KMP

This project demonstrates how to open a map location in both **Android** and **iOS** using Kotlin Multiplatform.

---

## 🎥 Demo
Here is a short demo of the app in action:

![Demo](assets/demo.gif)

---

## 🚀 Features
- Open maps on **Android** and **iOS**.
- Pass latitude, longitude, and label.
- Uses `expect`/`actual` implementation for cross-platform support.

---

## 📱 Usage

### Common Code
```kotlin
expect fun openMap(latitude: Double, longitude: Double, label: String)
