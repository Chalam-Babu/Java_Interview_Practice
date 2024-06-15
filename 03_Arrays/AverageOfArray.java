/*
 * Question: Calculate the average of all elements in an array.
 * Sample Input: n = 5, elements = 10 20 30 40 50
 * Expected Output: Average of array elements = 30.0
 */

import java.util.Scanner;

public class AverageOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        double average = sum / n;
        System.out.println("Average of array elements = " + average);
        sc.close();
    }
}
