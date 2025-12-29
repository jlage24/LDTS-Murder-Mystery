## LDTS_11_04 - Murder Mystery

Murder Mystery is a terminal-based mystery game inspired by the classic board game Cluedo. Players take on the role of a detective navigating through a mansion to collect clues and solve a murder mystery. The game challenges players to identify the correct suspect, weapon, and room before making their final accusation.

This project was developed by *Diogo Afonso (up202406470@fe.up.pt)*, *João Lage (up202406458@fe.up.pt)*, and *João Maia (up202406371@fe.up.pt)* for LDTS 2025/26.

---

### IMPLEMENTED FEATURES

#### Core Gameplay

- **Arena Navigation** - The player can move through the mansion using arrow keys (↑↓←→), with collision detection preventing movement through walls.

- **Clue Collection System** - Clues are scattered throughout the mansion as question marks (`?`). When the player walks over a clue, it is automatically collected and added to their notebook.

- **Detective Notebook** - Press `N` to open the notebook, which displays all suspects, weapons, and rooms. Collected clues are marked with `[X]`, while undiscovered ones show `[ ]`.

- **Accusation System** - Press `A` to make your final accusation using a combination-lock style interface. Use arrow keys to navigate and select a suspect, weapon, and room, then press ENTER to submit.

- **Win/Lose Conditions** - If your accusation matches the hidden solution, you win! Otherwise, the game reveals the correct answer and you lose.

#### Technical Features

- **State Pattern Implementation** - Seamless transitions between different game screens (Menu, Game, Notebook, Accusation, Win/Lose states).

- **MVC Architecture** - Clear separation between game logic (Model), rendering (View), and input handling (Controller).

- **Random Mystery Generation** - Each game generates a random solution and distributes clues throughout the mansion.

#### Screenshots

![Menu Screen](screenshots/old_menu.png)

*Main menu with navigation options*

![Game Arena](screenshots/old_arena.png)

*Player exploring the mansion and collecting clues*

![Detective Notebook](screenshots/old_notebook.png)

*Notebook showing collected clues marked with [X]*

![Accusation Screen](screenshots/old_accusation.png)

*Making the final accusation*

![Win Screen](screenshots/old_win.png)

*You win!*

![Lose Screen](screenshots/old_lose.png)

*You lose...*

---

### PLANNED FEATURES

The following features are planned for the final delivery:

- **Detailed Mansion Map** - A proper Cluedo mansion layout with distinct rooms (Study, Hall, Lounge, Library, Dining Room, Billiard Room, Kitchen, Conservatory, Ballroom, Cellar).

- **Culprit Chase Mechanic** - The murderer will actively hunt the player throughout the mansion. If caught, the player loses the game, adding tension and urgency to the investigation.

- **Difficulty Levels** - Easy, Normal, and Hard modes with different culprit speeds, and optional constraints.

- **Step Counter & Time Limit** - Track player movement and add optional step/time constraints for increased challenge.

- **Enhanced UI** - A prettier visual experience, featuring a HUD displaying current statistics (steps taken, clues found, distance to culprit, etc.).

---

### DESIGN

#### STATE PATTERN FOR GAME SCREENS

**Problem in Context**

The game needs to switch between multiple different screens (Main Menu, Game Arena, Notebook, Accusation, Win Screen, Lose Screen), each with its own rendering logic and input handling. Having all this logic in a single class would violate the Single Responsibility Principle and create a massive, unmaintainable class.

**The Pattern**

We applied the **State Pattern**. This pattern allows different game screens to be represented as different state subclasses, each with their own `step()` method that handles rendering and input. The game can switch between states by simply changing which state object is active.

**Implementation**

The following figure shows how the pattern's roles were mapped to the application classes:

![State Pattern Diagram](diagrams/state_pattern.png)

These classes can be found in the following files:
- [State.java](../src/main/java/com/t11g04/cluedo/states/State.java)
- [MenuState.java](../src/main/java/com/t11g04/cluedo/states/MenuState.java)
- [GameState.java](../src/main/java/com/t11g04/cluedo/states/GameState.java)
- [NotebookState.java](../src/main/java/com/t11g04/cluedo/states/NotebookState.java)
- [AccusationState.java](../src/main/java/com/t11g04/cluedo/states/AccusationState.java)
- [WinState.java](../src/main/java/com/t11g04/cluedo/states/WinState.java)
- [LoseState.java](../src/main/java/com/t11g04/cluedo/states/LoseState.java)

**Consequences**

Benefits:
- Each game screen has its own class with focused responsibilities
- Adding new screens (e.g., Settings, Pause Menu) is straightforward
- State transitions are explicit and easy to follow
- No complex conditional logic for determining which screen to show

Liabilities:
- More classes to maintain (7 state classes)
- Slight memory overhead from maintaining state objects

---

#### MVC PATTERN FOR SEPARATION OF CONCERNS

**Problem in Context**

The game needs to handle three distinct responsibilities: managing game data (positions, clues, solution), rendering that data to the terminal, and processing user input. Mixing these concerns in single classes would create tight coupling and make testing difficult.

**The Pattern**

We applied the **Model-View-Controller (MVC)** pattern. This architectural pattern separates the application into three interconnected components:
- **Model**: Holds game data and business logic
- **View**: Renders the model to the screen
- **Controller**: Handles user input and updates the model

**Implementation**

![MVC Diagram](diagrams/mvc_pattern.png)

**Model Classes:**
- [Arena.java](../src/main/java/com/t11g04/cluedo/model/game/Arena.java)
- [Player.java](../src/main/java/com/t11g04/cluedo/model/game/elements/Player.java)
- [Notebook.java](../src/main/java/com/t11g04/cluedo/model/game/Notebook.java)
- [Solution.java](../src/main/java/com/t11g04/cluedo/model/game/Solution.java)

**View Classes:**
- [ArenaViewer.java](../src/main/java/com/t11g04/cluedo/viewer/game/ArenaViewer.java)
- [NotebookViewer.java](../src/main/java/com/t11g04/cluedo/viewer/menu/NotebookViewer.java)
- [MenuViewer.java](../src/main/java/com/t11g04/cluedo/viewer/menu/MenuViewer.java)

**Controller Classes:**
- [ArenaController.java](../src/main/java/com/t11g04/cluedo/controller/game/ArenaController.java)
- [AccusationController.java](../src/main/java/com/t11g04/cluedo/controller/menu/AccusationController.java)

**Consequences**

Benefits:
- Clear separation of concerns makes code easier to understand
- Views can be changed without affecting game logic
- Models can be unit tested independently of rendering
- Multiple views could display the same model differently

Liabilities:
- More files and structure to navigate
- May feel over-engineered for simple screens

---

#### BUILDER PATTERN FOR MYSTERY GENERATION

**Problem in Context**

Creating a game arena involves complex initialization: generating a random solution, distributing clues, setting up the player, loading the map, and ensuring everything is consistent. Doing this in the Arena constructor would violate the Single Responsibility Principle and make the constructor extremely complex.

**The Pattern**

We applied the **Builder Pattern** through `MysteryBuilder` and `ArenaBuilder`. These classes encapsulate the complex construction logic and provide a clean interface for creating fully-initialized Arena objects.

**Implementation**

![Builder Diagram](diagrams/builder.png)

These classes can be found in:
- [MysteryBuilder.java](../src/main/java/com/t11g04/cluedo/model/game/MysteryBuilder.java)
- [ArenaBuilder.java](../src/main/java/com/t11g04/cluedo/model/game/arena/ArenaBuilder.java)
- [LoaderArenaBuilder.java](../src/main/java/com/t11g04/cluedo/model/game/arena/LoaderArenaBuilder.java)

**Consequences**

Benefits:
- Complex construction logic is isolated and reusable
- Easy to create different types of arenas (random, loaded from file)
- Arena class stays simple and focused on its core responsibilities
- **Helper classes like `Distributor` can operate on the built arena**

Liabilities:
- Additional classes increase overall code volume
- Builder interface must be carefully designed to remain flexible

---

#### KNOWN CODE SMELLS

##### 1. Large Class - Arena
The `Arena` class has grown to handle many responsibilities: storing walls, managing the player, tracking clues, and holding the solution. This could be refactored by extracting some responsibilities into separate classes (e.g., a `ClueManager` or `GameState` class).

##### 2. Feature Envy - ArenaController
The `ArenaController` frequently accesses and manipulates the internal state of `Arena` and `Player` objects. This suggests that some of the logic in the controller might belong in the model classes themselves.

##### 3. Data Class - Position
The `Position` class is essentially a data container with getters and navigation methods. While simple, it could potentially be made immutable to prevent unintended modifications.

##### 4. Primitive Obsession - Color Codes
Colors are represented as strings (e.g., "#FFFFFF", "#FFD700") throughout the codebase. Creating a `Color` enum or class would make the code more type-safe and prevent typos.

---

### TESTING

#### Test Coverage

To improve the reliability of our test suite, the team opted to include JaCoCo for code coverage reporting.

![Test Coverage Report](test_coverage/test_coverage.png)

We have implemented unit tests for the core game logic:
- **SolutionTest**: Verifies that accusation checking works correctly
- **NotebookTest**: Tests clue collection and tracking
- **AccusationTest**: Validates the accusation selection interface
- **ArenaTest**: Tests collision detection and boundaries
- **PositionTest**: Verifies position navigation methods
- **MenuTest**: Tests menu navigation
- **LoaderArenaBuilderTest**: Verifies that the arena loader works correctly

**Test Results:** 30 tests passing

**Current Coverage:** 32% instruction coverage, 20% branch coverage

#### How to Run Tests

```bash
./gradlew test
```

View the detailed report at: `build/reports/jacoco/test/html/index.html`

---

### SELF-EVALUATION

Work distribution across the team:

- **Diogo Afonso**: 25% - Development of unit tests, contribution to core game logic, and support across several gameplay features.
- **João Lage**: 50% - Core game architecture (State Pattern, MVC), implementation of the game loop, main model classes, controllers, UI/UX for multiple screens, major gameplay logic, and most documentation.
- **João Maia**: 25% - UI/UX implementation for key game screens and contribution to interface refinement and usability improvements.

All team members participated in design discussions, code reviews, and project planning meetings.