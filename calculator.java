import java.util.Scanner;

public class calculator {

    // Method for Addition
    public static void add(int a, int b) {
        System.out.println("Result: " + (a + b));
    }

    // Method for Subtraction
    public static void sub(int a, int b) {
        System.out.println("Result: " + (a - b));
    }

    // Method for Multiplication
    public static void mul(int a, int b) {
        System.out.println("Result: " + (a * b));
    }

    // Method for Division
    public static void div(int a, int b) {
        if (b != 0) {
            System.out.println("Result: " + (a / b));
        } else {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculation = true;

        while (continueCalculation) {
            // Display menu
            System.out.println("\n--- Calculator Menu ---");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            int choice = scanner.nextInt();

            if (choice >= 1 && choice <= 4) {
                // Get operands
                System.out.print("Enter first number: ");
                int a = scanner.nextInt();
                System.out.print("Enter second number: ");
                int b = scanner.nextInt();

                // Perform operation
                switch (choice) {
                    case 1:
                        add(a, b);
                        break;
                    case 2:
                        sub(a, b);
                        break;
                    case 3:
                        mul(a, b);
                        break;
                    case 4:
                        div(a, b);
                        break;
                }
            } else if (choice == 5) {
                continueCalculation = false;
                System.out.println("Exiting calculator. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please select a valid option.");
            }
        }

        scanner.close();
    }
}
