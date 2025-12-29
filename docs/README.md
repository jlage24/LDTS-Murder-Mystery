# LDTS_11_04 - Murder Mystery

## Game Description

Murder Mystery is a terminal-based mystery game inspired by the classic board game Cluedo. Players take on the role of a detective navigating through a mansion to collect clues and solve a murder mystery. The game features three difficulty levels where the culprit actively hunts the player, adding tension and urgency to the investigation. Players must identify the correct suspect, weapon, and room before being caught or making an incorrect accusation.

This project was developed by *Diogo Afonso (up202406470@fe.up.pt)*, *João Lage (up202406458@fe.up.pt)*, and *João Maia (up202406371@fe.up.pt)* for LDTS 2025/26.

---

## Implemented Features

- **Arena Navigation** - The player can move through the mansion using arrow keys (↑↓←→), with collision detection preventing movement through walls.
- **Clue Collection System** - Clues are scattered throughout the mansion as question marks (`?`). When the player walks over a clue, it is automatically collected and added to their notebook.
- **Detective Notebook** - Press `N` to open the notebook, which displays all suspects, weapons, and rooms in a tabbed interface. Collected clues are marked with `[X]`, while undiscovered ones show `[ ]`.
- **Accusation System** - Press `A` to make your final accusation using a combination-lock style interface. Use arrow keys to navigate and select a suspect, weapon, and room, then press ENTER to submit.
- **Win/Lose Conditions** - If your accusation matches the hidden solution, you win the case! Otherwise, the game reveals the correct answer and you lose.
- **Difficulty Levels** - Three difficulty modes (EASY, NORMAL, HARD) with different culprit speeds and behaviors, selectable from the main menu.
- **Culprit Chase Mechanic** - The murderer actively hunts the player throughout the mansion using intelligent pathfinding. If caught, the player loses immediately.
- **BFS Pathfinding AI** - The culprit uses Breadth-First Search algorithm to find optimal paths to chase the player through the mansion's corridors.
- **Potion Mechanic (HARD Mode)** - Special potion items spawn on the map in HARD difficulty that temporarily slow down the culprit when collected.
- **HUD with Proximity Warnings** - A heads-up display shows game statistics and warns the player when the culprit is getting dangerously close.
- **In-Game Instructions** - Press `I` at any time during gameplay to view the instructions screen explaining controls and objectives.
- **Credits Screen** - Displays team information and contributions.
- **Animated Menu** - Main menu features animated blood particle effects for atmospheric presentation.
- **Auto-Centered Display** - The game view automatically centers on screen for optimal visual experience.
- **Random Mystery Generation** - Each game generates a random solution and distributes clues throughout the mansion using the Builder pattern.

---

## Planned Features

All the planned features were successfully implemented.

---

## Design

### General Structure

#### Problem in Context
The game needs to manage multiple distinct screens (Main Menu, Game Arena, Notebook, Accusation, Instructions, Credits, Win/Lose screens), each with its own rendering logic and input handling. Additionally, the game requires clear separation between data management, visual presentation, and user interaction to maintain code quality and testability.

#### The Pattern
We applied two main architectural patterns: the **Model-View-Controller (MVC)** pattern for separating concerns and the **State Pattern** for managing different game screens. MVC is an architectural pattern commonly used in GUI applications that divides the application into three interconnected components. The State Pattern is a behavioral design pattern that lets an object alter its behavior when its internal state changes.

#### Implementation
Our implementation divides classes by responsibility: models store game data and business logic, controllers handle user input and update models, and viewers render the visual representation. Each game screen is represented as a distinct State subclass with its own `step()` method.

<p align="center" justify="center">
  <img src="diagrams/mvc_pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 1. Model-View-Controller pattern design</i></b>
</p>

<p align="center" justify="center">
  <img src="diagrams/new_state_pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 2. State Pattern implementation</i></b>
</p>

These classes can be found in the following files:
- [State.java](../src/main/java/com/t11g04/cluedo/states/State.java)
- [MenuState.java](../src/main/java/com/t11g04/cluedo/states/MenuState.java)
- [GameState.java](../src/main/java/com/t11g04/cluedo/states/GameState.java)
- [NotebookState.java](../src/main/java/com/t11g04/cluedo/states/NotebookState.java)
- [AccusationState.java](../src/main/java/com/t11g04/cluedo/states/AccusationState.java)
- [InstructionsState.java](../src/main/java/com/t11g04/cluedo/states/InstructionsState.java)
- [CreditsState.java](../src/main/java/com/t11g04/cluedo/states/CreditsState.java)
- [WinState.java](../src/main/java/com/t11g04/cluedo/states/WinState.java)
- [LoseState.java](../src/main/java/com/t11g04/cluedo/states/LoseState.java)

#### Consequences
The use of these patterns in the current design allows the following benefits:
- The several states that represent different game screens become explicit in the code, instead of relying on a series of flags.
- Clear separation of concerns makes code easier to understand and maintain.
- Each game screen has its own class with focused responsibilities (Single Responsibility Principle).
- Adding new screens is straightforward without modifying existing code (Open/Closed Principle).
- Models can be unit tested independently of rendering logic.

### Arena Builder

#### Problem in Context
Creating a game arena involves complex initialization: loading the map layout from a file, generating a random murder solution, distributing clues throughout the mansion, positioning the player and culprit, and ensuring consistency. Performing all this logic in the Arena constructor would violate the Single Responsibility Principle and make the constructor extremely complex and difficult to test.

#### The Pattern
We applied the **Builder Pattern** through the `ArenaBuilder` hierarchy. This creational design pattern allows constructing complex objects step-by-step and provides different implementations for creating arenas in various ways (loaded from files, randomly generated, etc.).

#### Implementation
The `ArenaBuilder` is an abstract class that defines the construction interface, while `LoaderArenaBuilder` is a concrete implementation that reads map layouts from files. The `MysteryBuilder` helper class handles the random generation and distribution of clues on the built arena.

<p align="center" justify="center">
  <img src="diagrams/new_builder.png"/>
</p>
<p align="center">
  <b><i>Fig 3. Builder pattern for arena construction</i></b>
</p>

These classes can be found in the following files:
- [ArenaBuilder.java](../src/main/java/com/t11g04/cluedo/model/game/arena/ArenaBuilder.java)
- [LoaderArenaBuilder.java](../src/main/java/com/t11g04/cluedo/model/game/arena/LoaderArenaBuilder.java)
- [MysteryBuilder.java](../src/main/java/com/t11g04/cluedo/model/game/MysteryBuilder.java)

#### Consequences
Benefits of applying the Builder pattern:
- Complex construction logic is isolated and reusable.
- Easy to create different types of arenas (random, loaded from file, procedurally generated).
- Arena class stays simple and focused on its core responsibilities.
- Construction steps can be deferred or run conditionally.

### GUI Abstraction Layer

#### Problem in Context
Directly using the Lanterna library throughout the codebase would create tight coupling between our game logic and a specific GUI framework. This violates the Dependency Inversion Principle (DIP) as high-level game modules would depend directly on the low-level Lanterna library.

#### The Pattern
We applied the **Facade Pattern** (conceptually) to create a simplified interface to the Lanterna subsystem. This structural design pattern provides a simple interface to a complex subsystem, allowing us to include only the features that really matter to our game.

#### Implementation
We created a `GUI` interface that defines only the methods our game needs, and `LanternaGUI` implements this interface using Lanterna internally.

<p align="center" justify="center">
  <img src="diagrams/gui_pattern.png"/>
</p>
<p align="center">
  <b><i>Fig 4. Facade pattern for GUI abstraction</i></b>
</p>

These classes can be found in the following files:
- [GUI.java](../src/main/java/com/t11g04/cluedo/gui/GUI.java)
- [LanternaGUI.java](../src/main/java/com/t11g04/cluedo/gui/LanternaGUI.java)

#### Consequences
- Isolates our code from the complexity of the Lanterna subsystem.
- Promotes testability by allowing mock GUI implementations.
- Makes it possible to replace Lanterna with another library in the future.

### Strategy Pattern for Difficulty

#### Problem in Context
The game offers three difficulty levels (EASY, NORMAL, HARD) that alter gameplay behavior significantly. Implementing this with large conditional blocks would violate the Open/Closed Principle.

#### The Pattern
We applied the **Strategy Pattern** through the `Difficulty` enum. This allows difficulty-dependent behaviors (culprit speed, potion spawning) to be encapsulated.

#### Implementation
The `Difficulty` enum defines three levels, and game classes like `Arena` and `Culprit` check the current difficulty to adjust behavior dynamically.

These classes can be found in the following files:
- [Difficulty.java](../src/main/java/com/t11g04/cluedo/model/game/Difficulty.java)

#### Consequences
Benefits of applying the Strategy pattern:
- Easy to add new difficulty levels without modifying existing code
- Difficulty-specific behavior is explicit rather than hidden in conditionals
- Each difficulty level can be tested independently
- Complies with Open/Closed Principle

Drawbacks:
- Behavior for each difficulty must be checked at runtime
- Some coupling between Arena and Difficulty enum

---

## Known Code Smells

Despite our efforts to maintain clean code, some code smells remain or were amplified by the new features:

### Large Class - Arena
The `Arena` class was already large, and with the addition of **Culprit**, **Potion**, and **Difficulty** management, it now handles even more responsibilities. It stores walls, manages the player and culprit entities, tracks clues/potions, holds the solution, and coordinates game state. **Refactoring:** This should be decomposed by extracting specific managers (e.g., `EntityManager` for moving characters, `ItemManager` for clues/potions).

### Feature Envy - ArenaController
The `ArenaController` frequently accesses and manipulates the internal state of `Arena`, `Player`, and now the **Culprit**. Logic regarding the culprit's interaction with the player and the application of potion effects is largely handled in the controller rather than inside the model entities. **Refactoring:** Move interaction and effect logic into the `Player` and `Culprit` classes themselves.

### Data Class - Position
The `Position` class remains a data container with getters and simple navigation methods. With the new **pathfinding algorithm**, this class is used heavily but still lacks behavior of its own. **Refactoring:** Make `Position` immutable and perhaps add distance/adjacency logic directly to it.

### Primitive Obsession - Color Codes
Colors are still represented as strings (e.g., "#FFFFFF", "#FFD700") throughout the codebase. **Refactoring:** Create a `Color` enum or class to ensure type safety and centralized color management.

---

## Testing

### Test Coverage

To improve the reliability of our test suite, the team opted to include JaCoCo for code coverage reporting and PIT for mutation testing.

**Test Results:** All 269 tests passing.
**Coverage Summary:** 89% instruction coverage, 77% branch coverage.

### Screenshot of JaCoCo Coverage Report

<p align="center" justify="center">
  <img src="test_coverage/test_coverage_jacoco.png"/>
</p>
<p align="center">
  <b><i>Fig 5. JaCoCo code coverage report</i></b>
</p>

### Mutation Testing

<p align="center" justify="center">
  <img src="test_coverage/pitest.png"/>
</p>
<p align="center">
  <b><i>Fig 6. Pitest mutation testing report</i></b>
</p>

### Mutation Testing Results

**Final Mutation Coverage:** 31% (346/1133 mutations killed)
**Line Coverage:** 85% (1085/1272 lines)
**Test Strength:** 34%

#### Understanding Mutation Coverage

While line coverage measures which code is executed, mutation coverage measures
whether tests actually verify correct behavior. Our 31% mutation coverage means
that 31% of intentional bugs (mutations) introduced by PIT were caught by our tests.
This is significantly more meaningful than simple line coverage, as it demonstrates
that our tests have proper assertions and test different scenarios.

### How to Run Tests

To execute the unit tests and generate the coverage reports, run the following commands in the terminal:

**Run Unit Tests:**

```bash
./gradlew test
```

**Generate Mutation Testing Report:**

```bash
./gradlew pitest
```

**View Reports:**
- **JaCoCo Coverage:** `build/reports/jacoco/test/html/index.html`
- **Pitest Mutation:** `build/reports/pitest/index.html`

---

## Self-Evaluation

The work was divided equally among the team members, with everyone contributing to the game's architecture, logic, and testing.

- **Diogo Afonso**: 33.3% - Developed the potion system mechanics, implemented several game screens, and contributed to core game logic and collision detection.
- **João Lage**: 33.3% - Worked on advanced game logic and architecture, implemented the HUD system and additional game screens, developed extensive unit tests and dealt with documentation.
- **João Maia**: 33.3% - Implemented the culprit AI pathfinding algorithm (BFS), worked on UI/UX refinement, and contributed to the project's testing suite.

