/*
 * Question: Count the number of digits in a given integer.
 * Sample Input: 94521
 * Expected Output: Number of digits in 94521 = 5
 */

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int count = 0;

        if (n == 0) {
            count = 1;
        } else {
            n = Math.abs(n);
            while (n > 0) {
                count++;
                n /= 10;
            }
        }

        System.out.println("Number of digits in " + original + " = " + count);
        sc.close();
    }
}
