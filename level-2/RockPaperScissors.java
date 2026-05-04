import java.util.Scanner;

public class RockPaperScissors {

    // b. Create a Method to find the Computer Choice
    public static String getComputerChoice() {
        String[] options = {"Rock", "Paper", "Scissors"};
        int index = (int) (Math.random() * 3);
        return options[index];
    }

    // c. Create a Method to find the winner
    public static String findWinner(String user, String computer) {
        if (user.equalsIgnoreCase(computer)) return "Tie";
        
        if ((user.equalsIgnoreCase("Rock") && computer.equals("Scissors")) ||
            (user.equalsIgnoreCase("Paper") && computer.equals("Rock")) ||
            (user.equalsIgnoreCase("Scissors") && computer.equals("Paper"))) {
            return "User";
        }
        return "Computer";
    }

    // d. Method to find average/percentage and return 2D array
    public static String[][] calculateStats(int userWins, int compWins, int total) {
        String[][] stats = new String[2][2];
        stats[0][0] = "User Wins";
        stats[0][1] = String.format("%.2f%%", ((double) userWins / total) * 100);
        stats[1][0] = "Computer Wins";
        stats[1][1] = String.format("%.2f%%", ((double) compWins / total) * 100);
        return stats;
    }

    // e. Method to display results
    public static void displayResults(String[][] history, String[][] stats) {
        System.out.println("\n--- Game History ---");
        System.out.println("Round\tUser\tComp\tWinner");
        for (int i = 0; i < history.length; i++) {
            System.out.println((i+1) + "\t" + history[i][0] + "\t" + history[i][1] + "\t" + history[i][2]);
        }
        
        System.out.println("\n--- Final Stats ---");
        for (String[] row : stats) {
            System.out.println(row[0] + ": " + row[1]);
        }
    }

    // f. Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games to play: ");
        int rounds = sc.nextInt();
        
        String[][] history = new String[rounds][3];
        int uWins = 0, cWins = 0;

        for (int i = 0; i < rounds; i++) {
            System.out.print("Enter Rock, Paper, or Scissors: ");
            String userMove = sc.next();
            String compMove = getComputerChoice();
            String winner = findWinner(userMove, compMove);
            
            history[i][0] = userMove;
            history[i][1] = compMove;
            history[i][2] = winner;
            
            if (winner.equals("User")) uWins++;
            else if (winner.equals("Computer")) cWins++;
        }

        String[][] stats = calculateStats(uWins, cWins, rounds);
        displayResults(history, stats);
        sc.close();
    }
}