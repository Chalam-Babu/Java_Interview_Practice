/*
 * Question : Find common elements between two arrays.
 * Sample Input: arr1 = {1 2 3 4 5}, arr2 = {3 4 5 6 7}
 * Expected Output: Common elements: 3 4 5
 */

import java.util.Scanner;

public class CommonElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        System.out.print("Enter elements of first array: ");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        System.out.print("Enter elements of second array: ");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.print("Common elements: ");
        boolean foundAny = false;
        for (int i = 0; i < n1; i++) {
            for (int j = 0; j < n2; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.print(arr1[i] + " ");
                    foundAny = true;
                    break;
                }
            }
        }

        if (!foundAny) {
            System.out.print("No common elements found.");
        }
        System.out.println();
        sc.close();
    }
}
