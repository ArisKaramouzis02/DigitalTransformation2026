package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The user enters an int and the program
 * calculates and prints the absolute value,
 * which is always positive. So, for example,
 * abs(-3) = 3, and abs(3) = 3
 */

public class AbsApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int abs;

        System.out.println("Please enter the first and second number: ");
        num = sc.nextInt();

        abs = num < 0 ? -num : num;

        System.out.println("The absolute value is: " + abs);


    }
}
