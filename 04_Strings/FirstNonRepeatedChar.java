/*
 * Question: Find the first non-repeated (unique) character in a string.
 * Sample Input: swiss
 * Expected Output: First non-repeated character: w
 */

import java.util.Scanner;

public class FirstNonRepeatedChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int[] freq = new int[256];
        for (int i = 0; i < str.length(); i++) {
            freq[(int) str.charAt(i)]++;
        }

        char result = '\0';
        for (int i = 0; i < str.length(); i++) {
            if (freq[(int) str.charAt(i)] == 1) {
                result = str.charAt(i);
                break;
            }
        }

        if (result != '\0') {
            System.out.println("First non-repeated character: " + result);
        } else {
            System.out.println("No non-repeated character found.");
        }
        sc.close();
    }
}
