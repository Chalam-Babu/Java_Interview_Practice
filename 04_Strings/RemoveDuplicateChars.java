/*
 * Question: Remove duplicate characters from a string, keeping first occurrence.
 * Sample Input: programming
 * Expected Output: progamin
 */

import java.util.Scanner;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean[] seen = new boolean[256];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!seen[(int) ch]) {
                result.append(ch);
                seen[(int) ch] = true;
            }
        }

        System.out.println("String after removing duplicates: " + result.toString());
        sc.close();
    }
}
