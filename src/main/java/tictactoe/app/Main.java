package tictactoe.app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Tic Tac Toe");
        int dimension = GameSetup.promptBoardDimension(scanner);
        new GameSession(scanner, dimension).run();
    }
}
