/*
 * Question: Find the ASCII value of a given character.
 * Sample Input: A
 * Expected Output: ASCII value of A = 65
 */

import java.util.Scanner;

public class AsciiValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        int asciiValue = (int) ch;
        System.out.println("ASCII value of " + ch + " = " + asciiValue);
        sc.close();
    }
}
