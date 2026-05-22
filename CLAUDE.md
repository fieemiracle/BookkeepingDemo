# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Android bookkeeping app (Kotlin, View-based XML UI). Single-module project targeting Android API 36, minSdk 24.

## Build & Run Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Install on connected device/emulator
./gradlew installDebug

# Run unit tests (JVM)
./gradlew test

# Run a single unit test class
./gradlew test --tests "com.example.bookkeepingdemo.ExampleUnitTest"

# Run instrumented tests (requires connected device/emulator)
./gradlew connectedAndroidTest

# Clean build
./gradlew clean
```

## Architecture

- **Single module**: `:app` — `com.example.bookkeepingdemo`
- **UI layer**: Traditional Android Views with XML layouts (`res/layout/`), no Jetpack Compose
- **Entry point**: `MainActivity` — sets up edge-to-edge display and applies system bar insets
- **Dependency catalog**: `gradle/libs.versions.toml` — all library versions are centralized here; always add new deps via the catalog

## Key Dependencies

| Library | Purpose |
|---|---|
| `androidx.appcompat` | Base activity/fragment support |
| `androidx.constraintlayout` | Primary layout engine |
| `com.google.android.material` | Material Design components |
| `androidx.activity-ktx` | `ComponentActivity` extensions |
| `junit` | Unit tests (JVM) |
| `androidx.test.espresso` | Instrumented UI tests |

## Tech Constraints

- Java 11 source/target compatibility
- `kotlin.code.style=official` enforced
- minifyEnabled is off in release builds (proguard rules at `app/proguard-rules.pro`)
