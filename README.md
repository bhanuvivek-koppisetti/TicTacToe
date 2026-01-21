# Tic Tac Toe Game - Java Implementation

## Overview
A command-line based Tic Tac Toe game for two players implemented in Java. The game provides an intuitive interface for players to make moves and includes comprehensive input validation and game state management.

## Features
- ✅ 3x3 game board with clear visual representation
- ✅ Two-player gameplay (Player X and Player O)
- ✅ Turn-based alternating moves
- ✅ Input validation for row and column positions
- ✅ Real-time board display after each move
- ✅ Winner detection (rows, columns, diagonals)
- ✅ Draw detection when board is full
- ✅ Play-again functionality
- ✅ Clear game instructions for players
- ✅ Comprehensive code documentation

## Project Structure

```
TicTacToe/
├── TicTacToe.java    - Main game class with game loop logic
├── Board.java        - Board management and game state
└── README.md         - This file
```

## How to Compile and Run

### On Windows:
```bash
javac TicTacToe.java Board.java
java TicTacToe
```

### On macOS/Linux:
```bash
javac TicTacToe.java Board.java
java TicTacToe
```

## Game Instructions

1. **Starting the Game**: Run the application and you will see the game board and instructions
2. **Making Moves**: 
   - Enter your move in the format: `row column`
   - Example: `0 1` means row 0, column 1 (top row, middle cell)
   - Board positions are indexed from 0 to 2
3. **Board Layout**:
   ```
      0   1   2
     -----------
   0 | _ | _ | _ |
     -----------
   1 | _ | _ | _ |
     -----------
   2 | _ | _ | _ |
     -----------
   ```
4. **Winning Conditions**:
   - Get three of your symbols in a row (horizontal)
   - Get three of your symbols in a column (vertical)
   - Get three of your symbols diagonally
5. **Game End**: The game ends when someone wins or the board is full (draw)
6. **Play Again**: After each game, you'll be asked if you want to play again

## Input Validation

The game validates all player inputs:
- **Out of Bounds**: Rejects moves outside the 0-2 range
- **Occupied Cells**: Prevents placing symbols on already occupied cells
- **Format Errors**: Ensures input is two space-separated integers
- **Non-numeric Input**: Handles non-numeric entries gracefully

## Class Descriptions

### TicTacToe.java
The main game controller class that:
- Manages the overall game flow and turn management
- Displays game instructions and board updates
- Processes player moves and validates input
- Checks for game-end conditions (win or draw)
- Handles the play-again functionality

**Key Methods**:
- `play()` - Main game loop
- `playGameRound()` - Executes one complete game
- `processPlayerMove()` - Handles and validates player input
- `displayInstructions()` - Shows game rules to players
- `askPlayAgain()` - Prompts for another game

### Board.java
Manages the 3x3 game board and game state:
- Maintains the board grid
- Displays the current board state
- Validates moves
- Detects winners by checking all winning combinations
- Detects draw conditions

**Key Methods**:
- `display()` - Renders the board to console
- `placeSymbol()` - Places a player's symbol
- `isValidMove()` - Validates move within bounds and empty
- `isWinner()` - Checks if a player has won
- `isFull()` - Checks if board is completely filled

## Example Game Session

```
╔════════════════════════════════════════╗
║      WELCOME TO TIC TAC TOE GAME       ║
╚════════════════════════════════════════╝

Game Instructions:
- Two players will play: Player 1 (X) and Player 2 (O)
...

   0   1   2
  -----------
0 |   |   |   |
  -----------
1 |   |   |   |
  -----------
2 |   |   |   |
  -----------

Player X, enter your move (row column): 1 1

   0   1   2
  -----------
0 |   |   |   |
  -----------
1 |   | X |   |
  -----------
2 |   |   |   |
  -----------

Player O, enter your move (row column): 0 0
...
```

## Error Handling

The game handles various error scenarios gracefully:
- Invalid input format
- Out-of-bounds coordinates
- Occupied cell placement attempts
- Non-numeric input
- All errors prompt the user to try again without ending the game

## Future Enhancements

Possible improvements to the game:
- Single-player mode with AI opponent
- Difficulty levels for AI
- Game statistics (wins, losses, draws)
- Move history
- Undo functionality
- Network multiplayer support
- GUI version with JavaFX or Swing

## Author Notes

This implementation follows best practices:
- Clear separation of concerns (Game logic in TicTacToe, Board state in Board)
- Comprehensive code documentation
- Input validation at all stages
- User-friendly error messages
- Well-structured code with meaningful method and variable names
