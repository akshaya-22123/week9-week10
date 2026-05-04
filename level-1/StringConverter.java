import java.util.Scanner;

public class StringConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // a. Take user input using the Scanner nextLine() method
        System.out.println("Enter the text:");
        String userInput = scanner.nextLine();

        // b. Convert using user-defined method (ASCII logic)
        String customLower = toLowerCaseCustom(userInput);

        // d. Use built-in toLowerCase() for comparison
        String builtInLower = userInput.toLowerCase();

        // c & d. Compare the two strings using the user-defined method and display result
        boolean areEqual = compareStrings(customLower, builtInLower);

        System.out.println("\nCustom Lowercase: " + customLower);
        System.out.println("Built-in Lowercase: " + builtInLower);
        System.out.println("Are both results identical? " + areEqual);
        
        scanner.close();
    }

    // b. Method using charAt() and ASCII logic (Difference of 32)
    public static String toLowerCaseCustom(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            // If character is Uppercase (A-Z), add 32 to get Lowercase
            if (c >= 'A' && c <= 'Z') {
                result += (char) (c + 32);
            } else {
                result += c;
            }
        }
        return result;
    }

    // c. Method to compare two strings using charAt()
    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}