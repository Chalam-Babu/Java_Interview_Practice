/*
 * Question: Find the largest of two numbers.
 * Sample Input: 45 78
 * Expected Output: Largest number is 78
 */

import java.util.Scanner;

public class LargestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("Largest number is " + a);
        } else if (b > a) {
            System.out.println("Largest number is " + b);
        } else {
            System.out.println("Both numbers are equal");
        }
        sc.close();
    }
}
