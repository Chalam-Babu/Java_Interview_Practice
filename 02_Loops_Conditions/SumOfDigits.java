/*
 * Question: Find the sum of digits of a given number.
 * Sample Input: 1234
 * Expected Output: Sum of digits of 1234 = 10
 */

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int sum = 0;
        n = Math.abs(n);

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }

        System.out.println("Sum of digits of " + original + " = " + sum);
        sc.close();
    }
}
