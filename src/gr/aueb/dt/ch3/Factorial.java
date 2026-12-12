package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The user enters an integer and the program
 * calculates the factorial of n
 *
 * The factorial of 5 is denoted
 * by 5! = 1 * 2 * 3 * 4 * 5
 */

public class Factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int inputNumber = 0;
        int facto = 1;
        int i = 1;

        System.out.println("Please enter a number ");
        inputNumber = sc.nextInt();

        while (i <= inputNumber){
            facto *= i;
            i++;
        }

        System.out.println("Factorial is: " + facto);

    }
}
