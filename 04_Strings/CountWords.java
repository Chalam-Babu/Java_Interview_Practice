/*
 * Question: Count the number of words in a given sentence.
 * Sample Input: Java is a powerful programming language
 * Expected Output: Number of words = 6
 */

import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Number of words = 0");
            sc.close();
            return;
        }

        String[] words = sentence.split("\\s+");
        System.out.println("Number of words = " + words.length);
        sc.close();
    }
}
