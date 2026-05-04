import java.util.Scanner;

public class DeckOfCards {

    public static void main(String[] args) {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
        
        // b. Calculate number of cards
        int n = suits.length * ranks.length;
        
        // c. Initialize deck
        String[] deck = initializeDeck(suits, ranks, n);
        
        // d. Shuffle deck
        deck = shuffleDeck(deck, n);
        
        // e. Distribute to players
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of players: ");
        int x = sc.nextInt();
        System.out.print("Enter number of cards per player: ");
        int cardsPerPlayer = sc.nextInt();

        if (x * cardsPerPlayer <= n) {
            String[][] playersCards = distributeCards(deck, x, cardsPerPlayer);
            // f. Print players and their cards
            printPlayersCards(playersCards);
        } else {
            System.out.println("Not enough cards in the deck for " + x + " players.");
        }
    }

    // c. Method to Initialize deck
    public static String[] initializeDeck(String[] suits, String[] ranks, int n) {
      String[] deck = new String[n];
        int k = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[k++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    // d. Method to Shuffle deck
    public static String[] shuffleDeck(String[] deck, int n) {
        for (int i = 0; i < n; i++) {
            // Step 2: Generate random card number between i and n
            int randomCardNumber = i + (int) (Math.random() * (n - i));
            
            // Step 3: Swap current card with random card
            String temp = deck[i];
            deck[i] = deck[randomCardNumber];
            deck[randomCardNumber] = temp;
        }
        return deck;
    }

    // e. Method to Distribute cards
    public static String[][] distributeCards(String[] deck, int players, int cardsPerPlayer) {
        String[][] playersCards = new String[players][cardsPerPlayer];
        int cardIndex = 0;
        for (int i = 0; i < players; i++) {
            for (int j = 0; j < cardsPerPlayer; j++) {
                playersCards[i][j] = deck[cardIndex++];
            }
        }
        return playersCards;
    }

    // f. Method to Print
    public static void printPlayersCards(String[][] playersCards) {
        for (int i = 0; i < playersCards.length; i++) {
            System.out.print("Player " + (i + 1) + ": ");
            for (int j = 0; j < playersCards[i].length; j++) {
                System.out.print(playersCards[i][j] + (j == playersCards[i].length - 1 ? "" : ", "));
            }
            System.out.println();
        }
    }
}