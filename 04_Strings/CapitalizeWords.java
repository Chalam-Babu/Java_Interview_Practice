/*
 * Question: Capitalize the first letter of every word in a sentence.
 * Sample Input: hello world from java
 * Expected Output: Hello World From Java
 */

import java.util.Scanner;

public class CapitalizeWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        String[] words = sentence.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                result.append(Character.toUpperCase(words[i].charAt(0)));
                result.append(words[i].substring(1).toLowerCase());
            }
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        System.out.println("Capitalized: " + result.toString());
        sc.close();
    }
}
