# GeoQuiz Android App

GeoQuiz is an Android quiz application developed for **CSC202 Task 1**. The app tests users with five geography-related True/False questions.

## Features

* 5 geography True/False questions
* **TRUE** and **FALSE** answer buttons
* **NEXT** and **PREV** navigation
* Arrow icons for navigation buttons
* **CHEAT** activity that allows the user to reveal the correct answer
* Cheating status is displayed when an answer has actually been revealed
* Uses **ViewModel** to preserve quiz state
* Supports screen rotation without losing the current question or cheating status
* Anti-cheat functionality prevents users from avoiding the cheating result by rotating the Cheat Activity

## Technologies Used

* Kotlin
* Android Studio
* Android SDK
* Android Jetpack ViewModel
* XML layouts

## Project Structure

* `MainActivity` – Main quiz screen and user interaction
* `QuizViewModel` – Stores quiz questions and maintains quiz state
* `CheatActivity` – Displays the correct answer when the user chooses to cheat
* `activity_main.xml` – Main quiz interface
* `activity_cheat.xml` – Cheat screen interface

## How to Run

1. Clone or download this repository.
2. Open the project in **Android Studio**.
3. Allow Gradle to sync and download the required dependencies.
4. Run the application on an Android emulator or connected Android device.

## Quiz Behaviour

The user can answer each question using the TRUE or FALSE buttons. The NEXT and PREV buttons allow the user to move between questions.

The CHEAT button opens a separate Cheat Activity. If the user selects **Show Answer**, the correct answer is revealed and the question is marked as cheated.

The app also maintains the quiz state when the device is rotated.
