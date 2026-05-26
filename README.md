# README

## User Listing Poc App

A modern Android application built using **Kotlin** following **MVVM + Clean Architecture** principles.  
The project demonstrates scalable app architecture, separation of concerns, and modern Android development best practices.

---

## Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Clean Architecture
- Coroutines & Flow
- Hilt Dependency Injection
- Retrofit
- JUnit & Mockito
- StateFlow

---

## Architecture

The application follows **Clean Architecture** with clear separation between layers.

### Presentation Layer
Responsible for UI rendering and state management.

Components:
- ViewModel
- UI State Handling
- Compose UI Screens

Responsibilities:
- Handles UI logic
- Observes state changes
- Interacts with domain layer through use cases

---

### Domain Layer
Contains the core business logic of the application.

Components:
- UseCases
- Domain Models
- Repository Contracts

Responsibilities:
- Business rules
- Independent from Android framework
- Acts as bridge between presentation and data layers

---

### Data Layer
Handles data operations and external sources.

Components:
- Repository Implementations
- API Services
- DTOs / Mappers

Responsibilities:
- Network calls
- Data transformation
- Repository implementation

---

## Project Structure

```text
com.pocapp.users
│
├── data
│   ├── remote
│   ├── repository
│   └── model
│
├── domain
│   ├── model
│   ├── repository
│   └── usecase
│
├── presentation
│   ├── screen
│   ├── viewmodel
│   └── state
│
└── di
```

---

## Features

- Fetch users from API
- Clean and modular architecture
- Reactive UI using StateFlow
- Unit test support
- Dependency Injection with Hilt
- Error handling and loading states

---

## Testing

Unit tests are written using:

- JUnit
- Mockito
- Coroutine Test Library

Includes:
- ViewModel testing
- StateFlow testing
- Success and failure scenarios

---
<img width="1080" height="2340" alt="Screenshot_20260526_193920" src="https://github.com/user-attachments/assets/40daab1c-fb8f-4c1c-b0e6-018fe8f79827" />

<img width="1080" height="2340" alt="Screenshot_20260526_193936" src="https://github.com/user-attachments/assets/6c710b4d-c785-4eda-b85f-dc4d1546fcc8" />

