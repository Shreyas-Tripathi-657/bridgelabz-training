// Program to initialize, shuffle, and distribute a deck of playing cards to players
import java.util.Scanner;

class DeckOfCards {
    // Method to initialize deck of cards represented as "rank of suit"
    public static String[] initializeDeck(String[] suits, String[] ranks) {
        int numOfCards = suits.length * ranks.length;
        String[] deck = new String[numOfCards];
        int cardIndex = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {
                deck[cardIndex] = ranks[j] + " of " + suits[i];
                cardIndex++;
            }
        }
        return deck;
    }

    // Method to shuffle the deck by swapping each card with a random remaining card
    public static String[] shuffleDeck(String[] deck) {
        int totalCards = deck.length;
        for (int i = 0; i < totalCards; i++) {
            int randomCardNumber = i + (int) (Math.random() * (totalCards - i));
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }
        return deck;
    }

    // Method to distribute n cards evenly among x players into a 2D array
    public static String[][] distributeCards(String[] deck, int numberOfCards, int numberOfPlayers) {
        if (numberOfPlayers <= 0 || numberOfCards < 0 || numberOfCards > deck.length) {
            return null;
        }
        if (numberOfCards % numberOfPlayers != 0) {
            return null;
        }

        int cardsPerPlayer = numberOfCards / numberOfPlayers;
        String[][] players = new String[numberOfPlayers][cardsPerPlayer];
        int cardIndex = 0;

        for (int p = 0; p < numberOfPlayers; p++) {
            for (int c = 0; c < cardsPerPlayer; c++) {
                players[p][c] = deck[cardIndex];
                cardIndex++;
            }
        }
        return players;
    }

    // Method to print each player's dealt hand
    public static void printPlayerCards(String[][] players) {
        for (int p = 0; p < players.length; p++) {
            System.out.println("\nPlayer " + (p + 1) + " cards:");
            for (int c = 0; c < players[p].length; c++) {
                System.out.println("  - " + players[p][c]);
            }
        }
    }

    public static void main(String[] args) {
        // Create a Scanner Object
        Scanner input = new Scanner(System.in);

        // Define standard deck suits and ranks
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};

        try {
            // Initialize and shuffle deck
            String[] deck = initializeDeck(suits, ranks);
            int totalDeckSize = deck.length;
            deck = shuffleDeck(deck);

            // Take and validate number of cards to distribute
            System.out.print("Enter number of cards to distribute (0 to " + totalDeckSize + "): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. Please enter a valid integer.");
                return;
            }
            int numberOfCards = input.nextInt();

            // Take and validate number of players
            System.out.print("Enter number of players: ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid Input. Please enter a valid integer.");
                return;
            }
            int numberOfPlayers = input.nextInt();

            if (numberOfPlayers <= 0) {
                System.err.println("Invalid Input. Number of players must be at least 1.");
                return;
            }
            if (numberOfCards < 0 || numberOfCards > totalDeckSize) {
                System.err.println("Invalid Input. Number of cards must be between 0 and " + totalDeckSize + ".");
                return;
            }

            // Attempt even distribution
            String[][] players = distributeCards(deck, numberOfCards, numberOfPlayers);
            if (players == null) {
                System.err.println(numberOfCards + " cards cannot be evenly distributed among " + numberOfPlayers + " players.");
                return;
            }

            // Display each player's cards
            printPlayerCards(players);
        } catch (RuntimeException exception) {
            System.err.println("Error processing cards: " + exception.getMessage());
        } finally {
            // Close the Scanner Object
            input.close();
        }
    }
}
