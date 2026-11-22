## LDTS_05_g02 - Rogue-ish (pattent pending)

> Include here one or two paragraphs explaining the main idea of the project, followed by a sentence identifying who the authors are.

**Example**:

In this dungeon-crawling roguelike our hero has to delve into the 5 levels of the Dungeon of Yawgmoth to retrive the Amulet of Yendor at the very bottom! 

This project was developed by Mariana Morais (up202006319@up.pt), Matheus Goncalves Guerra (202205324@up.pt) and Martinho Borges Cogumbreiro (up202305817@up.pt) for LPOO 2026⁄27.



### IMPLEMENTED FEATURES

> This section should contain a list of implemented features and their descriptions. In the end of the section, include two or three screenshots that illustrate the most important features.

- Movement
- Level Swapping
- Enemies 


### PLANNED FEATURES

> This section is similar to the previous one but should list the features that are not yet implemented. Instead of screenshots you should include GUI mock-ups for the planned features.

- Each level is proceduraly generated and consists of a 3 × 3 grid, each cell of which may contain a room or a corridor node.
- The hero can engage in combat by moving into enemies to attack with a weapon equipped

### DESIGN

> This section should be organized in different subsections, each describing a different design problem that you had to solve during the project. Each subsection should be organized in four different parts:


- **Problem in Context.** The description of the design context and the concrete problem that motivated the instantiation of the pattern. Someone else other than the original developer should be able to read and understand all the motivations for the decisions made. When refering to the implementation before the pattern was applied, don’t forget to [link to the relevant lines of code](https://help.github.com/en/articles/creating-a-permanent-link-to-a-code-snippet) in the appropriate version.
- **The Pattern.** Identify the design pattern to be applied, why it was selected and how it is a good fit considering the existing design context and the problem at hand.
- **Implementation.** Show how the pattern roles, operations and associations were mapped to the concrete design classes. Illustrate it with a UML class diagram, and refer to the corresponding source code with links to the relevant lines (these should be [relative links](https://help.github.com/en/articles/about-readmes#relative-links-and-image-paths-in-readme-files). When doing this, always point to the latest version of the code.
- **Consequences.** Benefits and liabilities of the design after the pattern instantiation, eventually comparing these consequences with those of alternative solutions.

**Example of one of such subsections**:

------

#### THE JUMP ACTION OF THE KANGAROOBOY SHOULD BEHAVE DIFFERENTLY DEPENDING ON ITS STATE

**Problem in Context**

There was a lot of scattered conditional logic when deciding how the KangarooBoy should behave when jumping, as the jumps should be different depending on the items that came to his possession during the game (an helix will alow him to fly, driking a potion will allow him to jump double the height, etc.). This is a violation of the **Single Responsability Principle**. We could concentrate all the conditional logic in the same method to circumscribe the issue to that one method but the **Single Responsability Principle** would still be violated.

**The Pattern**

We have applied the **State** pattern. This pattern allows you to represent different states with different subclasses. We can switch to a different state of the application by switching to another implementation (i.e., another subclass). This pattern allowed to address the identified problems because […].

**Implementation**

The following figure shows how the pattern’s roles were mapped to the application classes.

![img]()

These classes can be found in the following files:

- [Character](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/Character.java)
- [JumpAbilityState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/JumpAbilityState.java)
- [DoubleJumpState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/DoubleJumpState.java)
- [HelicopterState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/HelicopterState.java)
- [IncreasedGravityState](https://web.fe.up.pt/~arestivo/page/courses/2021/lpoo/template/src/main/java/IncreasedGravityState.java)

**Consequences**

The use of the State Pattern in the current design allows the following benefits:

- The several states that represent the character’s hability to jump become explicit in the code, instead of relying on a series of flags.
- We don’t need to have a long set of conditional if or switch statements associated with the various states; instead, polimorphism is used to activate the right behavior.
- There are now more classes and instances to manage, but still in a reasonable number.

#### KNOWN CODE SMELLS

> This section should describe 3 to 5 different code smells that you have identified in your current implementation.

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

- John Doe: 40%
- Jane Doe: 60%
