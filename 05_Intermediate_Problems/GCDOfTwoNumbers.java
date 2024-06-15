/*
 * Question: Find the GCD (Greatest Common Divisor) of two numbers using Euclidean algorithm.
 * Sample Input: 48 18
 * Expected Output: GCD of 48 and 18 = 6
 */

import java.util.Scanner;

public class GCDOfTwoNumbers {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = b;
            b = a % b;
            a = remainder;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = gcd(a, b);
        System.out.println("GCD of " + a + " and " + b + " = " + result);
        sc.close();
    }
}
