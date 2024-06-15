/*
 * Question: Rotate an array to the left by k positions.
 * Sample Input: n = 5, elements = 1 2 3 4 5, k = 2
 * Expected Output: Array after left rotation by 2: 3 4 5 1 2
 */

import java.util.Scanner;

public class RotateArrayLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter number of positions to rotate left: ");
        int k = sc.nextInt();
        k = k % n;

        int[] rotated = new int[n];
        for (int i = 0; i < n; i++) {
            rotated[i] = arr[(i + k) % n];
        }

        System.out.print("Array after left rotation by " + k + ": ");
        for (int i = 0; i < n; i++) {
            System.out.print(rotated[i]);
            if (i < n - 1) System.out.print(" ");
        }
        System.out.println();
        sc.close();
    }
}
