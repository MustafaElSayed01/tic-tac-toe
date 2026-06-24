package tictactoe.app;

import java.util.Scanner;

public final class GameSetup {
    private GameSetup() {
    }

    public static int promptBoardDimension(Scanner scanner) {
        while (true) {
            System.out.println("Please enter board dimensions:");

            String input = scanner.nextLine().trim();

            try {
                int dimension = Integer.parseInt(input);
                if (dimension > 0) {
                    return dimension;
                }
            } catch (NumberFormatException ignored) {
                // Ask again below.
            }

            System.out.println("Board dimensions should be a positive integer!");
        }
    }
}
