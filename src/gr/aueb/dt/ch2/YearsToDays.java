package gr.aueb.dt.ch2;

import java.util.Scanner;

/**
 * The user inserts their age (assume it is an integer)
 * and the program calculates and returns the age in days format
 * Assume that one year = 365 days. For example, if the user inserts
 * 20 (years) then the output should be 7300 days
 */

public class YearsToDays {

    public static void main(String[] args) {

        //Declaration initialization
        Scanner input = new Scanner (System.in);
        int ageInYears = 0;
        int days = 0;
        //We can also use: final int DAYS_IN_YEARS = 365; (final = we can't change it later)

        //Data binding
        System.out.println("Type your age: ");
        ageInYears = input.nextInt();

        days = ageInYears * 365;
        //Or we can use: days = ageInYears * DAYS_IN_YEARS;

        //Print result
        System.out.printf("Your age in days is = %d\n", days);

    }
}
