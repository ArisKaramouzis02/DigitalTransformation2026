package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Calculate the power of an int with
 * method that returns the base raised
 * int a power, base^power
 *
 * In the main method the user inserts 2 ints,
 * the base and the power, then the power method is invoked
 * and then the user gets feedback
 */

public class PowerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int power = 0;
        int base = 0;
        int result = 0;

        System.out.println("Enter base: ");
        base = sc.nextInt();

        System.out.println("Enter power: ");
        power = sc.nextInt();

        result = bp(base, power);

        System.out.println("The result is: " + result);

    }

    public static int bp(int base, int power) {
        int result = 1;

        for (int i = 1; i <= power; i++) {
            result *= base;
        }

        return result;
    }
}
