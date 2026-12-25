
# GameCharacterManagementSystem
A Java console application demonstrating encapsulation and data validation
- JDK 21 or later.
- IntelliJ IDEA, or a terminal with `java` and `javac` available.

## Supported Operations

- Display all characters.
- Find a character by ID.
- Heal a character.
- Apply damage.
- Check current and maximum health.
- Change maximum health.
## Run in IntelliJ IDEA

1. Open the `GameCharacterManagementSystem` project folder.
2. Select an installed JDK under **File > Project Structure > Project > SDK**.
3. Open `src/Main.java`.
4. Run the `main()` method using the run button next to it.
5. Enter menu choices in the Run console.

## Run from a Terminal

Open a terminal in the project root and compile the source files:

```sh
javac -d out src/GameCharacter.java src/Main.java
```

Start the application:

```sh
java -cp out Main
```

## Manual Verification

Start a fresh application and select the Mage character with ID `2`, initial health `60`, and maximum health `100`. Perform the following actions in order:

| Action | Expected result |
| --- | --- |
| Heal by 20 | Accepted; health becomes 80 |
| Heal by -2 | Rejected; health remains 80 |
| Heal by 0 | Rejected; health remains 80 |
| Take 30 damage | Accepted; health becomes 50 |
| Heal by 60 | Rejected; health remains 50 |
| Take 70 damage | Accepted; health becomes 0 |
| Change maximum health to -1 | Rejected; maximum health remains 100 |
| Search for ID 999 | Character not found |
| Heal after defeat | Rejected; health remains 0 |
| Take damage after defeat | Rejected; health remains 0 |

Also enter letters instead of an integer to verify that the application requests another input.
## UML Class Diagram

![UML Class Diagram](docs/uml-diagram.svg)

[PlantUML source](docs/uml-diagram.puml)
