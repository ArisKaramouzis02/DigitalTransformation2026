package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The user enters an integer and the program calculates the sum
 * from 1 to the number that
 * the user entered
 */
public class SumApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner (System.in);
        int i = 0;
        int n = 0;
        int sum = 0;

        //Input data
        System.out.println("Please enter a number: ");
        n = sc.nextInt();

        //Process the data
        while (i <= n);{
            sum += i;       //sum = sum + i;
            i++;
        }

        //Print the results
        System.out.println("The sum is: " + sum);

    }
}
