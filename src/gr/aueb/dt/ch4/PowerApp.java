package gr.aueb.dt.ch4;


import java.util.Scanner;

/**
 * The user inserts the base and power and the
 * program calculates and prints the base^power
 * For instance 2^10 = 1024
 */

public class PowerApp {

    public static void main(String[] args) {

        //Declaration and Initialization
        Scanner sc = new Scanner(System.in);
        int base;
        int power;
        int result = 1;

        //Input
        System.out.println("Please enter a base number");
        base = sc.nextInt();
        System.out.println("Please enter a power number");
        power = sc.nextInt();


        for (int i = 1; i <= power; i++) {
            result *= base;
        }

        System.out.printf("%d^%d = %d\n", base, power, result);
    }
}
