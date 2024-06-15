/*
 * Question: Find the longest word in a given sentence.
 * Sample Input: Java is a wonderful programming language
 * Expected Output: Longest word: programming (11 characters)
 */

import java.util.Scanner;

public class LongestWord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        String[] words = sentence.split("\\s+");
        String longestWord = "";

        for (String word : words) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        System.out.println("Longest word: " + longestWord + " (" + longestWord.length() + " characters)");
        sc.close();
    }
}
