# LemonadeApp-Compose

An Android application built using Jetpack Compose that simulates the process of making lemonade through an interactive user interface. The application demonstrates state management, user interaction, and composable UI design in modern Android development.

---

## Overview

This application guides the user through four steps of making lemonade:

1. Selecting a lemon from a tree
2. Squeezing the lemon multiple times
3. Drinking the lemonade
4. Restarting the process

The interface updates dynamically based on user interaction, showcasing how state can be managed in Jetpack Compose.

---

## Screenshots

### Interface Design

![Interface Design](screenshots/design.png)

### Running Application

![Running Application](screenshots/emulator.png)

---

## Technologies Used

* Kotlin
* Jetpack Compose
* Android Studio
* Material3

---

## Features

* Interactive UI with clickable images
* State management using `remember` and `mutableStateOf`
* Conditional UI rendering using `when`
* Randomized interaction (lemon squeezing count)
* Dynamic UI updates based on user actions

---

## Implementation Details

The application uses a state-driven approach to control UI behavior.

* `currentStep` determines which screen is displayed
* `squeezeCount` controls how many times the lemon must be tapped
* `when` is used to switch between UI states
* `clickable` modifier handles user interaction

Each stage of the lemonade-making process is represented visually using images and text.

---

## Project Structure

```text
app/
 ├── java/com/example/lemonade/
 │    ├── MainActivity.kt
 │    └── LemonApp.kt
 │
 ├── res/
 │    ├── drawable/
 │    │    ├── lemon_tree.png
 │    │    ├── lemon_squeeze.png
 │    │    ├── lemon_drink.png
 │    │    └── lemon_restart.png
 │
 │    ├── values/
 │    │    └── strings.xml
```

---

## How to Run

1. Clone the repository:

```
git clone https://github.com/LungeloMK/LemonadeApp-Compose.git
```

2. Open the project in Android Studio

3. Run the application on:

* Android Emulator
* Physical Android device

---

## Notes

* This project demonstrates interactive UI design using Jetpack Compose
* Focuses on state management and event handling
* Developed as part of a practical exercise

---

## Author

Lungelo
