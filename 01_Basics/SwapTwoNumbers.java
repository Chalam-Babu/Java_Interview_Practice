/*
 * Question: Swap two numbers without using a third variable.
 * Sample Input: a = 5, b = 10
 * Expected Output: After swap -> a = 10, b = 5
 */

import java.util.Scanner;

public class SwapTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Before swap -> a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swap  -> a = " + a + ", b = " + b);
        sc.close();
    }
}
