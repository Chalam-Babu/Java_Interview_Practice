/*
 * Question: Find the missing number in an array containing integers from 1 to n.
 * Sample Input: n = 5, elements = 1 2 4 5 (one number missing from 1 to 5)
 * Expected Output: Missing number = 3
 */

import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n (array should have n-1 elements from 1 to n): ");
        int n = sc.nextInt();

        int[] arr = new int[n - 1];
        System.out.print("Enter " + (n - 1) + " elements: ");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int i = 0; i < n - 1; i++) {
            actualSum += arr[i];
        }

        int missingNumber = expectedSum - actualSum;
        System.out.println("Missing number = " + missingNumber);
        sc.close();
    }
}
