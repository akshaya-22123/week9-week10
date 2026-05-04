import java.util.Scanner;
import java.util.Random;

public class VotingSystem {

    // a. Create a method to define random 2-digit ages
    public static int[] generateAges(int n) {
        int[] ages = new int;
        Random rand = new Random();
        for (int i = 0; i < n; i++) {
            // Generates random number between 10 and 99
            ages[i] = rand.nextInt(90) + 10; 
        }
        return ages;
    }

    // b. Create a method to validate age and return a 2D String array
    public static String[][] checkEligibility(int[] ages) {
        String[][] results = new String[ages.length][2];
        for (int i = 0; i < ages.length; i++) {
            results[i][0] = String.valueOf(ages[i]);
            if (ages[i] >= 18) {
                results[i][1] = "true"; // Can vote
            } else {
                results[i][1] = "false"; // Cannot vote (includes negatives per hint)
            }
        }
        return results;
    }

    // c. Create a method to display the 2D array in a tabular format
    public static void displayTable(String[][] data) {
        System.out.println("\nAge\tCan Vote");
        System.out.println("-------------------");
        for (String[] row : data) {
            System.out.println(row[0] + "\t" + row[1]);
        }
    }

    // d. Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of students (e.g., 10): ");
        int n = sc.nextInt();

        int[] ages = generateAges(n);
        String[][] eligibilityData = checkEligibility(ages);
        displayTable(eligibilityData);
        
        sc.close();
    }
}