//import java.util.Scanner;
//
//// Step 1: Create a custom exception class
//class NegativeAmountException extends Exception {
//    public NegativeAmountException(String message) {
//        super(message);
//    }
//}
//
//public class ExceptionHandling {
//
//    // Method to deposit amount
//    public static void deposit(double amount) throws NegativeAmountException {
//        if (amount < 0) {
//            throw new NegativeAmountException("Amount cannot be negative: " + amount);
//        } else {
//            System.out.println("Amount deposited successfully: $" + amount);
//        }
//    }
//
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        try {
//            System.out.print("Enter amount to deposit: ");
//            double amount = scanner.nextDouble();
//
//            // Call the deposit method
//            deposit(amount);
//        } catch (NegativeAmountException e) {
//            System.out.println("Exception caught: " + e.getMessage());
//        } catch (Exception e) {
//            System.out.println("Invalid input. Please enter a valid number.");
//        } finally {
//            scanner.close();
//            System.out.println("Transaction complete.");
//        }
//    }
//}
//
//import java.util.Scanner;
//
//public class ExceptionHandling {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        try {
//            // Input two integers
//            System.out.print("Enter the numerator: ");
//            int numerator = scanner.nextInt();
//
//            System.out.print("Enter the denominator: ");
//            int denominator = scanner.nextInt();
//
//            // Division operation
//            int result = numerator / denominator;
//            System.out.println("Result: " + result);
//
//            // Create an array and access an element
//            int[] numbers = {10, 20, 30};
//            System.out.print("Enter index to access (0-2): ");
//            int index = scanner.nextInt();
//
//            System.out.println("Element at index " + index + ": " + numbers[index]);
//
//        } catch (ArithmeticException ae) {
//            System.out.println("ArithmeticException caught: Division by zero is not allowed.");
//        } catch (ArrayIndexOutOfBoundsException aioobe) {
//            System.out.println("ArrayIndexOutOfBoundsException caught: Invalid index accessed.");
//        } catch (Exception e) {
//            System.out.println("General Exception caught: " + e.getMessage());
//        } finally {
//            scanner.close();
//            System.out.println("Program execution completed.");
//        }
//    }
//}

import java.util.Scanner;

public class ExceptionHandling {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Get input from user
            System.out.print("Enter a number to divide 100 by: ");
            int number = scanner.nextInt();

            // Perform division
            int result = 100 / number;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            // Handle division by zero
            System.out.println("Exception caught: Cannot divide by zero.");
        } catch (Exception e) {
            // Handle other exceptions
            System.out.println("Exception caught: Invalid input.");
        } finally {
            // Always executed
            scanner.close();
            System.out.println("Finally block executed. Resources released.");
        }
    }
}


