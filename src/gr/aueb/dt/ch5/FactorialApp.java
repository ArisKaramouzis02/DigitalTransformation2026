package gr.aueb.dt.ch5;

import java.util.Scanner;

/**
 * Calculate the factorial n! with
 * a method
 */

public class FactorialApp {

    public static void main(String[] args) {

        //Declaration and Initialization
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a number: ");
        int n = sc.nextInt();

        int result = facto(n);
        System.out.println(n + "! = " + result);

    }

    public static int facto(int n) {
        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
