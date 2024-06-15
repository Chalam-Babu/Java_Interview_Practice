/*
 * Question: Find the sum of all elements in an array.
 * Sample Input: n = 5, elements = 10 20 30 40 50
 * Expected Output: Sum of array elements = 150
 */

import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        System.out.println("Sum of array elements = " + sum);
        sc.close();
    }
}
