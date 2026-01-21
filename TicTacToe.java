/**
 * Tic Tac Toe Game - Main Game Class
 * 
 * This class manages the overall game flow, including:
 * - Game initialization
 * - Turn management
 * - Win/Draw detection
 * - Game replay functionality
 */

import java.util.Scanner;

public class TicTacToe {
    private Board board;
    private Scanner scanner;
    private char currentPlayer;
    private String currentPlayerName;
    private static final char PLAYER_X = 'X';
    private static final char PLAYER_O = 'O';
    private static final String PLAYER_BHANU = "Bhanu";
    private static final String PLAYER_VIJAY = "Vijay";

    /**
     * Constructor initializes the game components
     */
    public TicTacToe() {
        this.board = new Board();
        this.scanner = new Scanner(System.in);
        this.currentPlayer = PLAYER_X;
        this.currentPlayerName = PLAYER_BHANU;
    }

    /**
     * Displays welcome message and game instructions
     */
    private void displayInstructions() {
        System.out.println();
        System.out.println("         ╔════════════════════════════════════════╗");
        System.out.println("         ║      WELCOME TO TIC TAC TOE GAME       ║");
        System.out.println("         ╚════════════════════════════════════════╝");
        System.out.println("\nGame Instructions:");
        System.out.println("- Two players will play: Bhanu (X) and Vijay (O)");
        System.out.println("- Players take turns placing their symbol on the 3x3 board");
        System.out.println("- First player to get 3 symbols in a row (horizontal, vertical, or diagonal) wins");
        System.out.println("- Enter your move as: row column (e.g., '0 1' for row 0, column 1)");
        System.out.println("- Board positions are indexed from 0 to 2");
        System.out.println("- If all cells are filled with no winner, the game is a draw\n");
    }

    /**
     * Starts the game loop
     */
    public void play() {
        displayInstructions();
        
        boolean playAgain = true;
        while (playAgain) {
            board = new Board();
            currentPlayer = PLAYER_X;
            playGameRound();
            playAgain = askPlayAgain();
        }
        
        System.out.println("\nThank you for playing Tic Tac Toe! Goodbye!");
        System.out.println();

        scanner.close();
    }

    /**
     * Executes one complete game round
     */
    private void playGameRound() {
        System.out.println("\n========== NEW GAME STARTED ==========");
        System.out.println("Game started between Bhanu and Vijay\n");
        board.display();

        while (true) {
            // Get player input
            boolean validMove = false;
            while (!validMove) {
                System.out.println(currentPlayerName + "'s turn to play");
                System.out.print("");
                validMove = processPlayerMove();
                System.out.println();
            }

            board.display();

            // Check for winner
            if (board.isWinner(currentPlayer)) {
                System.out.println("\nThe winner is " + currentPlayerName + "\n");
                break;
            }

            // Check for draw
            if (board.isFull()) {
                System.out.println("\n It's a DRAW! \n");
                break;
            }

            // Switch player
            if (currentPlayer == PLAYER_X) {
                currentPlayer = PLAYER_O;
                currentPlayerName = PLAYER_VIJAY;
            } else {
                currentPlayer = PLAYER_X;
                currentPlayerName = PLAYER_BHANU;
            }
        }
    }

    /**
     * Processes a player's move
     * 
     * @return true if move is valid and placed, false otherwise
     */
    private boolean processPlayerMove() {
        try {
            String input = scanner.nextLine().trim();
            String[] parts = input.split(" ");

            if (parts.length != 2) {
                System.out.println("Invalid input! Please enter exactly two numbers separated by a space.");
                
                return false;
            }

            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);

            if (!board.isValidMove(row, col)) {
                System.out.println("Invalid move! Cell is either occupied or out of bounds. Try again.");
                return false;
            }

            board.placeSymbol(row, col, currentPlayer);
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter two integers (0-2).");
            return false;
        } catch (Exception e) {
            System.out.println("An error occurred. Please try again.");
            return false;
        }
    }

    /**
     * Asks if players want to play again
     * 
     * @return true if players want to play again, false otherwise
     */
    private boolean askPlayAgain() {
        while (true) {
            System.out.print("Do you want to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("yes") || response.equals("y")) {
                return true;
            } else if (response.equals("no") || response.equals("n")) {
                return false;
            } else {
                System.out.println("Invalid input! Please enter 'yes' or 'no'.");
            }
        }
    }

    /**
     * Main method - Entry point of the application
     */
    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.play();
    }
}
