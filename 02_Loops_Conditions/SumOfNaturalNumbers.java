/*
 * Question: Calculate the sum of first n natural numbers.
 * Sample Input: 10
 * Expected Output: Sum of first 10 natural numbers = 55
 */

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum of first " + n + " natural numbers = " + sum);
        sc.close();
    }
}
