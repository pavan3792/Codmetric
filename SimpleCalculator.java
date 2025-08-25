import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean run = true;

        while (run) {
            System.out.println("\nChoose: 1.Add  2.Sub  3.Mul  4.Div  5.Exit");
            int choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Goodbye!");
                break;
            }

            System.out.print("Enter first number: ");
            double a = sc.nextDouble();
            System.out.print("Enter second number: ");
            double b = sc.nextDouble();

            try {
                switch (choice) {
                    case 1 -> System.out.println("Result = " + (a + b));
                    case 2 -> System.out.println("Result = " + (a - b));
                    case 3 -> System.out.println("Result = " + (a * b));
                    case 4 -> {
                        if (b == 0) throw new ArithmeticException("Cannot divide by zero!");
                        System.out.println("Result = " + (a / b));
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }
}