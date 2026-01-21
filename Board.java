/**
 * Board Class - Manages the 3x3 Tic Tac Toe Board
 * 
 * Responsibilities:
 * - Maintain the game board state
 * - Display the board to players
 * - Validate moves
 * - Check for winners
 * - Detect draw conditions
 */

public class Board {
    private static final int SIZE = 3;
    private char[][] grid;
    private static final char EMPTY = ' ';

    /**
     * Constructor initializes an empty 3x3 board
     */
    public Board() {
        this.grid = new char[SIZE][SIZE];
        initializeBoard();
    }

    /**
     * Initializes all cells with the EMPTY character
     */
    private void initializeBoard() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = EMPTY;
            }
        }
    }

    /**
     * Displays the current state of the board
     */
    public void display() {
        // System.out.println("\n");
        System.out.println("     Current Board:");
        // System.out.println("       ____________________________");
        // System.out.println();
        System.out.println("         0     1     2");
        System.out.println("       +-----+-----+-----+");
        
        for (int row = 0; row < SIZE; row++) {
            System.out.print("     " + row + " |  " + grid[row][0] + "  |  " + grid[row][1] + "  |  " + grid[row][2] + "  |");
            System.out.println();
            if (row < SIZE - 1) {
                System.out.println("       +-----+-----+-----+");
            }
        }
        System.out.println("       +-----+-----+-----+\n");
    }

    /**
     * Places a symbol on the board at the specified position
     * 
     * @param row the row position (0-2)
     * @param col the column position (0-2)
     * @param symbol the symbol to place ('X' or 'O')
     */
    public void placeSymbol(int row, int col, char symbol) {
        grid[row][col] = symbol;
    }

    /**
     * Checks if a move is valid (within bounds and cell is empty)
     * 
     * @param row the row position (0-2)
     * @param col the column position (0-2)
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            return false;
        }
        return grid[row][col] == EMPTY;
    }

    /**
     * Checks if the specified player has won
     * Checks for 3 in a row horizontally, vertically, or diagonally
     * 
     * @param player the player symbol ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean isWinner(char player) {
        // Check horizontal lines (3 in a row)
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col <= SIZE - 3; col++) {
                if (grid[row][col] == player && grid[row][col + 1] == player && grid[row][col + 2] == player) {
                    return true;
                }
            }
        }

        // Check vertical lines (3 in a column)
        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row <= SIZE - 3; row++) {
                if (grid[row][col] == player && grid[row + 1][col] == player && grid[row + 2][col] == player) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= SIZE - 3; row++) {
            for (int col = 0; col <= SIZE - 3; col++) {
                if (grid[row][col] == player && grid[row + 1][col + 1] == player && grid[row + 2][col + 2] == player) {
                    return true;
                }
            }
        }

        // Check anti-diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= SIZE - 3; row++) {
            for (int col = 2; col < SIZE; col++) {
                if (grid[row][col] == player && grid[row + 1][col - 1] == player && grid[row + 2][col - 2] == player) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Checks if the board is completely filled
     * 
     * @return true if all cells are filled, false otherwise
     */
    public boolean isFull() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col] == EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Gets the current state of a cell
     * 
     * @param row the row position
     * @param col the column position
     * @return the character at the specified position
     */
    public char getCell(int row, int col) {
        return grid[row][col];
    }
}
