# Tic-Tac-Toe (Java)

A console Tic-Tac-Toe game written in plain Java with no external dependencies. It plays a hardcoded game between two players and prints the board after each move.

## Features

- 3×3 board (the board size is configurable in code)
- Win detection for rows, columns, and both diagonals
- Draw detection when the board is full with no winner
- Rejects moves on occupied cells, out-of-range coordinates, and moves after the game has ended, each with a specific error message
- Validates the board size (must be positive)
- Text-based board display after every move

## Project structure

```
TicTakToe/
├── src/
│   ├── Client.java      # Entry point: sets up the game and plays a simulated match
│   ├── Game.java        # Game flow: turn order, move validation, win/draw status
│   ├── Board.java       # Grid state, win checking, board printing
│   ├── Cell.java        # A single board cell holding a Symbol
│   ├── Symbol.java      # Enum: X, O, EMPTY
│   ├── GameStatus.java  # Enum: INPROGRESS, WINNER_X, WINNER_O, DRAW
│   └── Player.java      # A player with a symbol and name
├── .gitignore
└── README.md
```

## Requirements

- JDK 17 or newer (the code uses `String.repeat`, which needs Java 11+)
- Optional: IntelliJ IDEA

## Running the project

### From IntelliJ IDEA

1. Open the project folder as a project.
2. Run `src/Client.java`.

### From the command line

```bash
javac -d out src/*.java
java -cp out Client
```

## Example output

```
Starting Tic-Tac-Toe simulation
 . | . | . 
-----------
 . | . | . 
-----------
 . | . | . 

Move 1: (0, 0)
 X | . | . 
...
Move 5: (2, 2)
GAME COMPLETED 
 X | O | O 
-----------
 . | X | . 
-----------
 . | . | X 

Final result: WINNER_X
```

## Using the game API

```java
Player x = new Player(Symbol.X, "Alice");
Player o = new Player(Symbol.O, "Bob");
Game game = new Game(x, o, 3);

game.makeMove(0, 0);   // row, col; players alternate automatically
game.printBoard();
GameStatus status = game.getGameStatus();  // INPROGRESS, WINNER_X, WINNER_O, or DRAW
```

Rows and columns are zero-based, from `0` to `size - 1`.

Invalid input throws a `RuntimeException` with a message describing the problem:

| Situation | Message |
|---|---|
| Coordinates outside the board | `Invalid move: (r, c) is outside the board` |
| Cell already has a symbol | `Cell (r, c) is already filled` |
| Move after the game has ended | `Invalid Move ,Game already completed` |
| Board size zero or negative | `IllegalArgumentException: Board size must be positive` |

## Known limitations

- Moves are hardcoded in `Client.java`. There is no interactive input yet.
