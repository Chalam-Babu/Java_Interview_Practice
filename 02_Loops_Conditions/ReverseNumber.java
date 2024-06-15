/*
 * Question: Reverse a given integer number.
 * Sample Input: 1234
 * Expected Output: Reversed number = 4321
 */

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int reversed = 0;

        while (n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        System.out.println("Original number = " + original);
        System.out.println("Reversed number = " + reversed);
        sc.close();
    }
}
