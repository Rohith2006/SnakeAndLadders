# Snake and Ladders Game

Java implementation of the classic Snake and Ladders board game with clean object-oriented design.

## Overview

Simple Snake and Ladders game supporting:
- Human and Bot players
- Configurable board with snakes and ladders
- Standard dice rolling mechanics
- Factory pattern for object creation

## How to Run

```bash
javac -cp . Application.java src/*.java components/*.java factory/*.java utils/*.java
java Application
```

## Class Diagrams

### Core Game Structure
```mermaid
classDiagram
    class Game {
        -Board board
        -List~Player~ players
        -Dice dice
        +addPlayer(Player)
        +start()
    }

    class Board {
        -List~Cell~ cells
        +getCell(int) Cell
        +setSnakes(Map)
        +setLadders(Map)
    }

    class Cell {
        -int cellNumber
        -List~PathModifier~ pathModifiers
    }

    class Dice {
        +roll() int
    }

    Game --> Board
    Game --> Player
    Game --> Dice
    Board --> Cell
    Cell --> PathModifier
```

### Player Types
```mermaid
classDiagram
    class Player {
        <<interface>>
        +getName() String
        +getPosition() int
        +makeMove(Board, Dice)
    }

    class Human {
        -String name
        -int currentCell
        +makeMove(Board, Dice)
    }

    class Bot {
        -String name
        -int currentCell
        +makeMove(Board, Dice)
    }

    Player <|-- Human
    Player <|-- Bot
```

### Path Modifiers
```mermaid
classDiagram
    class PathModifier {
        <<interface>>
        +getStart() int
        +getEnd() int
        +applyEffect(Player)
    }

    class Snake {
        -int startCell
        -int endCell
        +applyEffect(Player)
    }

    class Ladder {
        -int start
        -int end
        +applyEffect(Player)
    }

    PathModifier <|-- Snake
    PathModifier <|-- Ladder
```

### Factory Pattern
```mermaid
classDiagram
    class GameFactory {
        +createStandardGame() Game
        +createCustomGame(Board, Dice) Game
    }

    class BoardFactory {
        +createStandardBoard() Board
        +createCustomBoard(...) Board
    }

    class PlayerFactory {
        +createHumanPlayer(String) Player
        +createBotPlayer(String) Player
    }

    GameFactory --> Game
    BoardFactory --> Board
    PlayerFactory --> Player
```

## Design Patterns Used

1. **Factory Pattern**: GameFactory, BoardFactory, PlayerFactory
2. **Strategy Pattern**: Player interface with Human/Bot implementations
3. **Singleton Pattern**: InputManager for input handling

## Project Structure

```
SnakeAndLadders/
├── Application.java          # Main entry point
├── src/                     # Core game logic
│   ├── Game.java           # Game controller
│   ├── Board.java          # Game board
│   ├── Player.java         # Player interface
│   └── ...
├── components/             # Game components
│   ├── Human.java          # Human player
│   ├── Bot.java            # Bot player
│   ├── Snake.java          # Snake modifier
│   └── Ladder.java         # Ladder modifier
├── factory/               # Object factories
└── utils/                # Utilities
```

## Game Rules

1. Players start at position 0
2. Roll dice to move forward
3. Land on snake head → slide down to tail
4. Land on ladder base → climb up to top
5. First to reach position 100 wins
