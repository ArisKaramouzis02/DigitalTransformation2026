package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * Allows user to repeatedly enter two integers
 * in order to perform a division.
 * Exit when numerator is zero.
 * Division by zero is not allowed.
 */

public class DivisionApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numerator;
        int denominator;
        int result;

        while (true) {
            System.out.println("Type numerator (0 for exit)");
            numerator = sc.nextInt();

            if (numerator == 0) {
                System.out.println("Exiting...");
                break;
            }

            System.out.println("Type denominator");
            denominator = sc.nextInt();

            if (denominator == 0) {
                System.out.println("Denominator can't be 0");
                continue;
            }

            result = numerator / denominator;
            System.out.println("Answer is " + result);
        }
    }
}
