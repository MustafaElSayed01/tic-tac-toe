package tictactoe.app;

import tictactoe.core.TicTacToe;

import java.util.Scanner;

public class GameSession {
    private final Scanner scanner;
    private final int dimension;
    private final ScoreBoard scoreBoard = new ScoreBoard();

    public GameSession(Scanner scanner, int dimension) {
        this.scanner = scanner;
        this.dimension = dimension;
    }

    public void run() {
        while (true) {
            String result = playSingleGame();
            scoreBoard.recordResult(result);
            scoreBoard.print();

            if (!shouldPlayAgain()) {
                System.out.println("Thanks for playing!");
                return;
            }
        }
    }

    private String playSingleGame() {
        TicTacToe board = new TicTacToe(dimension);
        board.fillBoard("_".repeat(dimension * dimension));
        board.printGrid();

        char player = 'X';

        while (true) {
            System.out.printf("%c's turn%n", player);
            System.out.println("Enter coordinates as row column, for example: 2 3");

            int[] coordinates;
            do {
                coordinates = board.promptMove(scanner);
            } while (!board.attemptMove(player, coordinates));

            board.printGrid();

            String gameState = board.evaluateState();
            if (!gameState.equals("Game not finished")) {
                System.out.println(gameState);
                return gameState;
            }

            player = board.determinePlayer(player);
        }
    }

    private boolean shouldPlayAgain() {
        while (true) {
            System.out.println("Play again?");
            System.out.println("1. Yes");
            System.out.println("0. Exit");

            String input = scanner.nextLine().trim();
            if ("1".equals(input)) {
                return true;
            }
            if ("0".equals(input)) {
                return false;
            }

            System.out.println("Please enter 1 or 0.");
        }
    }
}
