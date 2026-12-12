package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * Counts the number of digits of an int that the user provides
 * For instance, if the number was 123, then the output should be 3.
 */

public class DigitsCount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;

        System.out.println("Type a number");
        int n = sc.nextInt();


        if (n == 0) {
            count = 1;
        } else{
            while (n != 0) {
                n /= 10;
                count++;
            }



        }
        System.out.println("Your number has " + count + " digits");
    }
    }
