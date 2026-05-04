import java.util.Scanner;

public class UppercaseCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String input = sc.nextLine();

        String manualUpper = manualToUpperCase(input);
        String builtInUpper = input.toUpperCase();

        System.out.println("Manual Result: " + manualUpper);
        System.out.println("Built-in Result: " + builtInUpper);

        if (compareStrings(manualUpper, builtInUpper)) {
            System.out.println("Results Match!");
        } else {
            System.out.println("Results Do Not Match.");
        }
    }

    public static String manualToUpperCase(String str) {
        String result = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                result += (char) (ch - 32);
            } else {
                result += ch;
            }
        }
        return result;
    }

    public static boolean compareStrings(String s1, String s2) {
        if (s1.length() != s2.length()) return false;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }
}