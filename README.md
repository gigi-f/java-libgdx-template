# Java LibGDX Template

A starter template for a top-down 2D game built with LibGDX and Java 21.

## Project Structure

- `core/` - Core game logic and rendering
- `desktop/` - Desktop launcher using LWJGL3

## Getting Started

1. **Clone the repository**
2. **Rename the project**: Search and replace "landsea" with your game name in:
    - `settings.gradle`
    - `build.gradle`
    - `core/build.gradle`
    - `desktop/build.gradle`
    - `.vscode/launch.json`
    - `.vscode/tasks.json`
3. **Build and Run**:
    ```bash
    ./gradlew build
    ./gradlew :desktop:run
    ```

## Requirements

- Java 21+
- Gradle 8.5+ (wrapper included)
