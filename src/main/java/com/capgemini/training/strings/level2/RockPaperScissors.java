// Program to play Rock-Paper-Scissors between user and computer and display game stats
import java.util.Scanner;

class RockPaperScissors {
    // Method to generate computer's choice using Math.random()
    public static String getComputerChoice() {
        String[] choices = {"rock", "paper", "scissors"};
        int randomIndex = (int) (Math.random() * choices.length);
        return choices[randomIndex];
    }

    // Method to validate whether a string is a valid move
    public static boolean isValidChoice(String choice) {
        return choice.equals("rock") || choice.equals("paper") || choice.equals("scissors");
    }

    // Method to determine the winner: returns "Player", "Computer", or "Draw"
    public static String determineWinner(String userChoice, String computerChoice) {
        if (userChoice.equals(computerChoice)) {
            return "Draw";
        }
        boolean playerWins = (userChoice.equals("rock") && computerChoice.equals("scissors"))
            || (userChoice.equals("paper") && computerChoice.equals("rock"))
            || (userChoice.equals("scissors") && computerChoice.equals("paper"));
        return playerWins ? "Player" : "Computer";
    }

    // Method to calculate average wins and win percentages in a 2D String array
    public static String[][] calculateStats(int playerWins, int computerWins, int draws, int totalGames) {
        double percentMultiplier = 100.0;
        double playerAvg = (double) playerWins / totalGames;
        double computerAvg = (double) computerWins / totalGames;
        double playerPct = playerAvg * percentMultiplier;
        double computerPct = computerAvg * percentMultiplier;
        double drawPct = ((double) draws / totalGames) * percentMultiplier;

        return new String[][]{
            {"Player", String.valueOf(playerWins), String.format("%.2f", playerAvg), String.format("%.2f%%", playerPct)},
            {"Computer", String.valueOf(computerWins), String.format("%.2f", computerAvg), String.format("%.2f%%", computerPct)},
            {"Draws", String.valueOf(draws), String.format("%.2f", (double) draws / totalGames), String.format("%.2f%%", drawPct)}
        };
    }

    // Method to display per-game results and overall win statistics
    public static void displayResults(String[][] gameHistory, String[][] stats) {
        System.out.println("\nGame\tPlayer\t\tComputer\tWinner");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < gameHistory.length; i++) {
            System.out.printf("%d\t%-10s\t%-10s\t%s%n",
                (i + 1), gameHistory[i][0], gameHistory[i][1], gameHistory[i][2]);
        }

        System.out.println("\nOverall Statistics:");
        System.out.println("Category\tWins\tAverage/Game\tWin %");
        System.out.println("--------------------------------------------------");
        for (int i = 0; i < stats.length; i++) {
            System.out.printf("%-10s\t%s\t%s\t\t%s%n",
                stats[i][0], stats[i][1], stats[i][2], stats[i][3]);
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);
        int minGames = 1;

        try {
            // Take and validate number of games
            System.out.print("Enter the number of games to play: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. Please enter a valid integer.");
                return;
            }
            int numberOfGames = input.nextInt();
            input.nextLine();
            if (numberOfGames < minGames) {
                System.err.println("Invalid Number. Must play at least 1 game.");
                return;
            }

            String[][] gameHistory = new String[numberOfGames][3];
            int playerWins = 0;
            int computerWins = 0;
            int draws = 0;

            // Play each round
            for (int i = 0; i < numberOfGames; i++) {
                String userChoice = "";
                while (!isValidChoice(userChoice)) {
                    System.out.print("Game " + (i + 1) + " - Enter rock, paper, or scissors: ");
                    userChoice = input.nextLine().trim().toLowerCase();
                    if (!isValidChoice(userChoice)) {
                        System.err.println("Invalid choice. Please enter rock, paper, or scissors.");
                    }
                }

                String computerChoice = getComputerChoice();
                String winner = determineWinner(userChoice, computerChoice);

                if (winner.equals("Player")) {
                    playerWins++;
                } else if (winner.equals("Computer")) {
                    computerWins++;
                } else {
                    draws++;
                }

                gameHistory[i][0] = userChoice;
                gameHistory[i][1] = computerChoice;
                gameHistory[i][2] = winner;
            }

            String[][] stats = calculateStats(playerWins, computerWins, draws, numberOfGames);
            displayResults(gameHistory, stats);
        } catch (RuntimeException exception) {
            System.err.println("Error processing game: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
