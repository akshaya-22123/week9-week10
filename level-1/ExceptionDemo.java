import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of names: ");
        int size = sc.nextInt();
        String[] names = new String[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.next();
        }

        // 1. Generate unhandled exception (will stop the program if called)
        // generateException(names); 

        // 2. Handle the exception
        handleException(names);
    }

    public static void generateException(String[] arr) {
        System.out.println("Accessing invalid index...");
        System.out.println(arr[arr.length]); // Accessing index equal to length
    }

    public static void handleException(String[] arr) {
        try {
            System.out.println("Attempting to access invalid index safely...");
            System.out.println(arr[arr.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught specific exception: Index is out of bounds!");
        } catch (RuntimeException e) {
            System.out.println("Caught generic runtime exception.");
        }
    }
}
