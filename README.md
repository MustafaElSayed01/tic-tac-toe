# Tic-Tac-Toe

A simple console-based Tic-Tac-Toe game written in Java.

## Overview

This application lets two players play Tic-Tac-Toe in the terminal on a board of any positive size. It validates moves, checks the game state after each turn, tracks score across multiple games, and lets the user replay or exit after each round.

## Features

- Play Tic-Tac-Toe in the console
- Choose the board size at startup
- Validate coordinates and reject occupied cells
- Detect wins, draws, and impossible board states
- Alternate turns between `X` and `O`
- Replay multiple games in one session
- Show a running score for `X`, `O`, and draws

## Current Architecture

```text
src/main/java/tictactoe/
├── app/
│   ├── GameSetup.java
│   ├── Main.java
│   ├── GameSession.java
│   └── ScoreBoard.java
└── core/
    └── TicTacToe.java
```

## Tech Stack

- Java 25
- Maven
- `Scanner` for console input
- `char[][]` for board storage
- `java.util` and core Java APIs only

## Gameplay

### Startup

When the app starts, it asks for a board dimension. The value must be a positive integer and is reused for every game in the session.

### Turn Flow

1. The current player is shown before each turn.
2. The console shows the coordinate format and example input.
3. The player enters row and column coordinates.
4. The game rejects invalid or occupied cells and asks again.
5. After each valid move, the board is printed.
6. The game checks for `X wins`, `O wins`, `Draw`, or `Impossible`.

### Between Games

When a game ends, the app prints the score and asks whether to play again.

1. Enter `1` to start another game with the same board size.
2. Enter `0` to exit the session.

## Run

From the project root:

```bash
mvn exec:java
```

On Windows:

```powershell
mvn exec:java
```

## Notes

- Coordinates are one-based, so the top-left cell is `1 1`.
- The board accepts any positive dimension, not just 3x3.
- The game ends immediately once a finished state is detected.
- `X`, `O`, and draw counts are accumulated across the whole session.
- Impossible boards are reported by the game logic, but they are not counted in the score.

## Author

Mustafa ElSayed - [github.com/MustafaElSayed01](https://github.com/MustafaElSayed01)
