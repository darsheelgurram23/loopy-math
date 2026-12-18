// Name: Darsheel Gurram
// Date: 12/13/2026
// Teacher: Mr. Scimeca
// Class: AP CSP 4A

import java.util.Scanner;

public class LoopyMath {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String again;

        // 1
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        long factorial = 1;
        for (int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        System.out.println(num + "! = " + factorial);



        // 2
        again = "y";
        while (again.equals("y")) {
            System.out.print("Enter a number greater than 1: ");
            int n = input.nextInt();
            while (n <= 1) {
                System.out.print("The number must be greater than 1. Try again: ");
                n = input.nextInt();
            }
            boolean prime = true;
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    prime = false;
                }
            }
            if (prime) {
                System.out.println(n + " is prime.");
            } else {
                System.out.println(n + " is not prime.");
            }
            System.out.print("Check another number? (y/n): ");
            again = input.next();
        }



        // 3
        again = "y";
        while (again.equals("y")) {
            System.out.print("Enter a: ");
            double a = input.nextDouble();
            System.out.print("Enter b: ");
            double b = input.nextDouble();
            System.out.print("Enter c: ");
            double c = input.nextDouble();
            double root1 = (-b + Math.sqrt(b * b - 4 * a * c)) / (2 * a);
            double root2 = (-b - Math.sqrt(b * b - 4 * a * c)) / (2 * a);
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);
            System.out.print("Try new values? (y/n): ");
            again = input.next();
        }



        // 4
        int first = 0;
        int second = 1;
        for (int i = 1; i <= 12; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();



        // 5
        again = "y";
        while (again.equals("y")) {
            System.out.print("Enter a positive integer: ");
            int number = input.nextInt();
            int sum = 0;
            while (number > 0) {
                sum = sum + number % 10;
                number = number / 10;
            }
            System.out.println("Sum of the digits: " + sum);
            System.out.print("Go again? (y/n): ");
            again = input.next();
        }



        // 6
        System.out.print("Enter a binary number: ");
        long binary = input.nextLong();
        int decimal = 0;
        int place = 1;
        while (binary > 0) {
            decimal = decimal + (int) (binary % 10) * place;
            place = place * 2;
            binary = binary / 10;
        }
        System.out.println("Decimal: " + decimal);

        input.close();
    }
}
