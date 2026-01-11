import java.util.Scanner;

public class NumberUtility {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n------------------------------");
            System.out.println("   NUMBER UTILITY PROGRAM");
            System.out.println("------------------------------");
            System.out.println("1. Check Prime Number");
            System.out.println("2. Check Palindrome");
            System.out.println("3. Calculate Factorial");
            System.out.println("4. Print Fibonacci Series");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter a number to check: ");
                    int p = scanner.nextInt();
                    if (isPrime(p)) {
                        System.out.println(p + " is a Prime Number.");
                    } else {
                        System.out.println(p + " is NOT a Prime Number.");
                    }
                    break;

                case 2:
                    System.out.print("Enter a number to check: ");
                    int pal = scanner.nextInt();
                    if (isPalindrome(pal)) {
                        System.out.println(pal + " is a Palindrome.");
                    } else {
                        System.out.println(pal + " is NOT a Palindrome.");
                    }
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    int f = scanner.nextInt();
                    System.out.println("Factorial of " + f + " is: " + calculateFactorial(f));
                    break;

                case 4:
                    System.out.print("Enter number of terms: ");
                    int terms = scanner.nextInt();
                    printFibonacci(terms);
                    break;

                case 5:
                    System.out.println("Exiting Application. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
        
        scanner.close();
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static boolean isPalindrome(int n) {
        int temp = n;
        int sum = 0;
        while (n > 0) {
            int r = n % 10;
            sum = (sum * 10) + r;
            n = n / 10;
        }
        return temp == sum;
    }

    public static long calculateFactorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void printFibonacci(int count) {
        int n1 = 0, n2 = 1, n3;
        System.out.print(n1 + " " + n2);
        
        for (int i = 2; i < count; ++i) {
            n3 = n1 + n2;
            System.out.print(" " + n3);
            n1 = n2;
            n2 = n3;
        }
        System.out.println();
    }
}
