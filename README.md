MasterCalc-Android
A feature-rich Android calculator project built with Kotlin and Jetpack Compose, designed to combine scientific calculations, programmer tools, and a clean, maintainable Android architecture.
Project status: In development
Update the feature checklist below as features are implemented and tested.

Overview
MasterCalc aims to provide a modern calculator experience for students, developers, and everyday users. The project focuses on accurate expression evaluation, a polished Material 3 interface, persistent calculation history, and well-structured, testable code.
Planned Features
- [ ] Basic arithmetic operations: addition, subtraction, multiplication, and division
- [ ] Scientific functions: trigonometry, logarithms, powers, roots, and factorial
- [ ] Parentheses and operator precedence
- [ ] Degree and radian modes
- [ ] Programmer calculator modes: binary, octal, decimal, and hexadecimal
- [ ] Bitwise operations: AND, OR, XOR, NOT, and shifts
- [ ] Calculation history with saved expressions
- [ ] Reuse and delete history entries
- [ ] Material 3 UI with light and dark themes
- [ ] Responsive layouts
- [ ] Unit tests for expression evaluation and calculation logic
- [ ] Automated build and test checks with GitHub Actions
Tech Stack
Technology	Purpose
Kotlin	Primary programming language
Jetpack Compose	Declarative UI
Material 3	UI components and design system
MVVM	Presentation architecture
Clean Architecture	Separation of application responsibilities
StateFlow	Reactive UI state
Kotlin Coroutines	Asynchronous programming
Room	Local persistence for calculation history
Hilt	Dependency injection
JUnit	Unit testing
GitHub Actions	CI automation
Only list technologies here that are actually used in the codebase.
Architecture
The intended architecture separates UI, domain logic, and data access:
UI (Jetpack Compose)
        |
 ViewModel / StateFlow
        |
  Domain Use Cases
        |
 Repository Interfaces
        |
 Data Layer (Room)
The expression evaluator is designed to be independent of the UI, making the calculation logic easier to test and maintain.
Project Structure
The structure below is a suggested organization. Adjust it to match the actual repository:
MasterCalc-Android/
├── app/
├── core/
│   ├── common/
│   └── design/
├── domain/
│   ├── evaluator/
│   └── usecase/
├── data/
│   ├── history/
│   └── repository/
├── feature/
│   ├── scientific/
│   ├── programmer/
│   ├── history/
│   └── settings/
└── README.md
Getting Started
Prerequisites
- Android Studio (a recent stable version)
- JDK version compatible with the project’s Gradle configuration
- Android SDK configured in Android Studio
- Git
Run locally
1. Clone the repository:
   git clone https://github.com/<your-username>/MasterCalc-Android.git
2. Open ProCalc-Android in Android Studio.
3. Allow Gradle to sync and download dependencies.
4. Connect an Android device or start an emulator.
5. Run the app configuration.
Replace <your-username> with your GitHub username. Confirm the repository URL and project setup before publishing this section.

Screenshots
Add screenshots of the implemented app here. Suggested screens:
Calculator	History	Programmer Mode
screenshots/calculator.png	screenshots/history.png	screenshots/programmer.png
Replace the paths above with real screenshots committed to the repository. Remove screens for features that are not implemented.
Testing
Add and maintain tests for cases such as:
- Operator precedence: 2 + 3 * 4
- Parentheses: 2 * (3 + 4)
- Division by zero
- Invalid or incomplete expressions
- Scientific functions and angle modes
- Number-base conversions and bitwise operations
Run tests from Android Studio, or from the project root using the Gradle wrapper:
./gradlew test
On Windows:
.\gradlew.bat test
Roadmap
- [ ] Build the calculator UI with Compose
- [ ] Implement and test the expression evaluator
- [ ] Add scientific functions and angle modes
- [ ] Add programmer mode and base conversions
- [ ] Persist calculation history with Room
- [ ] Add themes, accessibility, and responsive layouts
- [ ] Add unit tests and CI workflow
- [ ] Publish a demo video and release build
Contributions
This is a learning and portfolio project. Suggestions, bug reports, and constructive feedback are welcome. If contributing, please describe the change and include tests where appropriate.
Author
Aryansh Dhakad
- GitHub: Aryansh101
License
Choose and add a license before allowing reuse. For example, you may use the MIT License by adding a LICENSE file and updating this section:

Licensed under the MIT License. See LICENSE for details.

Do not claim a license until the corresponding file is present.
