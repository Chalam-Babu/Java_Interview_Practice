/*
 * Question: Print the Fibonacci series up to n terms.
 * Sample Input: 8
 * Expected Output: 0 1 1 2 3 5 8 13
 */

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(first);
            if (i < n) System.out.print(" ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
        sc.close();
    }
}
