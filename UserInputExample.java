import java.util.Scanner;

public class UserInputExample {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Enter your age: ");
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid age! Enter a number:");
                scanner.next(); // Discard invalid input
            }
            int age = scanner.nextInt();

            System.out.println("Hello " + name + "! You are " + age + " years old.");
        } // Scanner auto-closed here
    }
}
