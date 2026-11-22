## LDTS_05_g02 - Rogue-ish (pattent pending)

Rogue-ish is a text-based dungeon exploration game developed in Java using the Lanterna library. The player controls a hero who navigates through maze-like levels, collects coins, encounters different types of monsters, and tries to reach the exit to progress through the dungeon.

The game features predefined levels loaded from text files, walls that restrict movement, and three types of enemies with distinct behaviours: random movement, horizontal patrolling, and tracking the hero's last known position. The project focuses on object-oriented design, modularity, and software testing, providing a foundation for future features such as procedural level generation and combat.

This project was developed by Mariana Morais (up202006319@up.pt), Matheus Goncalves Guerra (202205324@up.pt) and Martinho Borges Cogumbreiro (up202305817@up.pt) for LDTS 2026⁄27.

### IMPLEMENTED FEATURES

- **Hero Movement**: The player can move the hero through the dungeon, navigating corridors and open spaces while respecting the boundaries defined by walls.

- **Level Swapping**: The game includes multiple predefined dungeon levels, stored in external text files. Doors are used as exit points for progressing between levels.

- **Enemies**: The game features three different types of monsters, each implementing its own movement behaviour:

  - **RandomMonster:** Generates random movements to neighbouring positions.

  - **PatrolMonster:** Moves horizontally and can reverse its direction.

  - **TrackingMonster:** Moves towards the hero's last known position, updating its target every seven turns.

- **Coin Collection**: Coins are distributed throughout the dungeon levels and can be collected by the hero.

- **Health System**: The hero has a health attribute that can be initialized with a default or custom value.

- **Level Loading**: The ArenaLoader class reads dungeon layouts from text files, identifying walls, coins, enemies, the hero's starting position and the exit door.

- **Text-Based Rendering**: Game elements are represented using characters and colours through the Lanterna library.


### PLANNED FEATURES

> This section is similar to the previous one but should list the features that are not yet implemented. Instead of screenshots you should include GUI mock-ups for the planned features.

- **Procedural Level Generation**: Instead of relying exclusively on predefined text-based maps, future levels will be generated procedurally. Each dungeon level is planned to consist of a 3 × 3 grid, where each cell may contain a room or a corridor node. This will increase replayability by allowing different dungeon layouts to be created.

- **Combat System**: The hero will be able to engage in combat with enemies by moving into their positions while carrying an equipped weapon. This will introduce additional gameplay mechanics and require further development of the existing health and enemy systems.

### DESIGN

SUPPORTING DIFFERENT MONSTER MOVEMENT BEHAVIOURS

**Problem in Context**

The game contains different types of monsters that must exhibit distinct movement behaviours. Implementing all movement rules inside a single monster class would increase complexity and require conditional statements to distinguish between enemy types.

**Design Approach**

The implementation uses inheritance and polymorphism to separate monster movement behaviours. The abstract Monster class defines a common interface through the abstract move() method, while each concrete monster subclass provides its own implementation.

**Implementation**

The abstract Monster class extends Element and declares the move() method. Three concrete subclasses implement different movement strategies:

- RandomMonster: generates random movements.

- PatrolMonster: moves horizontally and supports direction reversal.

- TrackingMonster: moves towards the hero's last known position.

Relevant source files:

- Monster.java

- RandomMonster.java

- PatrolMonster.java

- TrackingMonster.java

**Consequences**

This design separates the movement logic of different enemy types, improving readability and maintainability. New monster types can be introduced by extending the common base class and implementing their own movement behaviour.

However, inheritance also introduces some coupling between the base class and its subclasses. A composition-based approach could provide additional flexibility if movement behaviours need to be changed dynamically in future versions.

#### KNOWN CODE SMELLS

During the development of the game, we identified some areas of the code that could benefit from refactoring.

**1. Magic Numbers in TrackingMonster**

The `TrackingMonster` class uses the value `7` to determine how frequently the monster updates the hero's last known position.

This value is hardcoded, making the behaviour less configurable and its purpose less immediately clear.

A possible improvement would be to replace it with a named constant, such as `TRACKING_INTERVAL`.

**2. Duplicated Random Movement Logic**

The `RandomMonster` and `TrackingMonster` classes both contain logic for generating random movements.

This duplication may increase maintenance effort if the movement rules need to change.

A possible improvement would be to extract the shared random movement logic into a reusable method or component.

**3. Multiple Responsibilities in ArenaLoader**

The `ArenaLoader` class is responsible for reading level files, interpreting map characters and constructing the corresponding game elements.

Combining these responsibilities can make the class more difficult to maintain and extend, particularly if additional level formats are introduced.

A possible improvement would be to separate file reading, map parsing and object creation into dedicated components.

**4. Coupling Between Model and Rendering**

Some game model classes, such as `Coin`, `Wall` and the monster classes, contain rendering methods that depend directly on Lanterna's `TextGraphics`.

This creates coupling between the game model and the presentation library, potentially making it harder to change the graphical interface independently.

A possible improvement would be to move rendering responsibilities into dedicated view classes, keeping game logic separate from presentation.


### TESTING

Unit testing was performed using **JUnit 5** and **Mockito** to verify the correctness of the game's main components.

Tests were implemented for the following classes:

- **Model**: Position, Hero, Door, Coin, Wall, RandomMonster, PatrolMonster and TrackingMonster.

- **Arena**: Arena and ArenaLoader.

The tests cover object initialization, position handling, character movement, health management, enemy movement behaviour, level loading and rendering interactions.

**Mockito** was used to mock Lanterna's TextGraphics interface, allowing rendering methods to be tested without requiring an actual terminal interface. These tests verify that the expected characters are drawn at the correct positions.

Special attention was given to the different monster movement behaviours, including random movement, patrol direction changes and the TrackingMonster's target updates.

All implemented tests were executed using the Gradle command:

`./gradlew test`

The test suite completed successfully, confirming that the tested functionality behaved as expected.

### Code Coverage

Code coverage was measured using JaCoCo, integrated into the Gradle build.

The report was generated using:

./gradlew clean test jacocoTestReport

The results were:

| Package | Instruction Coverage | Branch Coverage |
|---|---:|---:|
| model | 83% | 77% |
| arena | 35% | 25% |
| default | 0% | 0% |
| **Total** | **44%** | **28%** |

#### JaCoCo Coverage Report

![JaCoCo Coverage Report](docs/testing/jacoco-coverage.png)

The model package achieved the highest coverage, reflecting the unit tests implemented for the game's entities and their behaviour.

The lower overall coverage is mainly due to application and arena functionality that is not yet extensively tested. Further integration and interaction tests may improve these results.

The coverage report was generated successfully with JaCoCo.

### Mutation Testing

Mutation testing was performed using **PIT (Pitest)**, integrated into the Gradle build, to evaluate the effectiveness of the implemented unit tests.

The analysis was executed using:

`./gradlew clean test pitest`

The results were:

| Metric | Result |
|---|---:|
| Line Coverage (PIT) | 57% |
| Generated Mutations | 157 |
| Killed Mutations | 67 |
| Mutation Score | 43% |
| Test Strength | 83% |
| Mutations with No Coverage | 76 |

The results show that the existing unit tests successfully detect most mutations in the code they exercise, as reflected by the 83% test strength.

However, the overall mutation score is lower because some parts of the application are not yet covered by the implemented tests.

Further tests targeting uncovered functionality and surviving mutations could improve these results.

#### PIT Mutation Testing Report

The following screenshot presents the PIT mutation testing results.

![PIT Mutation Testing Report](docs/testing/pitest-coverage.png)

[View the complete PIT Mutation Testing Report](docs/testing/pitest/index.html)

### SELF-EVALUATION

> In this section describe how the work regarding the project was divided between the students. In the event that members of the group do not agree on a work distribution, the group should send an email to the teacher explaining the disagreement.

**Example**:

To be completed by the group 