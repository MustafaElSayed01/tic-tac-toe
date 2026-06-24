package tictactoe.app;

public class ScoreBoard {
    private int xWins;
    private int oWins;
    private int draws;

    public void recordResult(String result) {
        switch (result) {
            case "X wins" -> xWins++;
            case "O wins" -> oWins++;
            case "Draw" -> draws++;
            default -> {
                // Impossible / unfinished results are not counted.
            }
        }
    }

    public void print() {
        System.out.println("Score:");
        System.out.printf("X: %d%n", xWins);
        System.out.printf("O: %d%n", oWins);
        System.out.printf("Draws: %d%n", draws);
    }
}
