package gr.aueb.dt.ch7;

import java.util.Scanner;

/**
 * This class is a placeholder for the Palindrome functionality
 * Palindromes are strings that read the same forwards and backwards
 * For instance, "madam" and "racecar" and "abcba" are palindromes
 */

public class Palindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s;
        boolean result;

        System.out.println("Insert a string:");
        s = sc.nextLine();

        result = isPalindrome(s);

        System.out.println(result);
    }



    public static boolean isPalindrome(String s) {

        for (int i = 0; i < s.length() / 2; i++) {
            if (s.charAt(i) != s.charAt(s.length() - 1 - i)) {
                return false;
            }
        }

        return true;
    }
}