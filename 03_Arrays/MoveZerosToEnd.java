/*
 * Question: Move all zeros to the end of the array while maintaining order of non-zero elements.
 * Sample Input: n = 7, elements = 0 1 0 3 12 0 5
 * Expected Output: Array after moving zeros: 1 3 12 5 0 0 0
 */

import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int insertPos = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[insertPos++] = arr[i];
            }
        }

        while (insertPos < n) {
            arr[insertPos++] = 0;
        }

        System.out.print("Array after moving zeros: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1) System.out.print(" ");
        }
        System.out.println();
        sc.close();
    }
}
