/*
 * Question: Check whether a given number is positive, negative, or zero.
 * Sample Input: -9
 * Expected Output: -9 is Negative
 */

import java.util.Scanner;

public class PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        double n = sc.nextDouble();

        if (n > 0) {
            System.out.println(n + " is Positive");
        } else if (n < 0) {
            System.out.println(n + " is Negative");
        } else {
            System.out.println("The number is Zero");
        }
        sc.close();
    }
}
