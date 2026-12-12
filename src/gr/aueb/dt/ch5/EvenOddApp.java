package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Defines two methods, isEven and isOdd,
 * that checks if an int is even or odd
 */

public class EvenOddApp {

    public static void main(String[] args) {

    }

    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }
}