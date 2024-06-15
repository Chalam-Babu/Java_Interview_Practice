/*
 * Question: Count the frequency of each character in a given string.
 * Sample Input: programming
 * Expected Output:
 * p = 1
 * r = 2
 * o = 1
 * g = 2
 * a = 1
 * m = 2
 * i = 1
 * n = 1
 */

import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int[] freq = new int[256];
        boolean[] visited = new boolean[256];

        for (int i = 0; i < str.length(); i++) {
            freq[(int) str.charAt(i)]++;
        }

        System.out.println("Character frequencies:");
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!visited[(int) ch]) {
                System.out.println("'" + ch + "' = " + freq[(int) ch]);
                visited[(int) ch] = true;
            }
        }
        sc.close();
    }
}
