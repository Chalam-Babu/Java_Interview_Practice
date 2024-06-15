/*
 * Question: Find the LCM (Least Common Multiple) of two numbers.
 *           LCM(a, b) = (a * b) / GCD(a, b)
 * Sample Input: 12 18
 * Expected Output: LCM of 12 and 18 = 36
 */

import java.util.Scanner;

public class LCMOfTwoNumbers {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = b;
            b = a % b;
            a = remainder;
        }
        return a;
    }

    public static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = lcm(a, b);
        System.out.println("LCM of " + a + " and " + b + " = " + result);
        sc.close();
    }
}
