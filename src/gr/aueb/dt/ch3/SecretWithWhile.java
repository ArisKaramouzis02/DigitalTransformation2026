package gr.aueb.dt.ch3;

import java.util.Scanner;

/**
 * The user repetedly tries to find the secret.
 * The loop stops when finally the user finds the secret
 */

public class SecretWithWhile {

    public static void main(String[] args) {

        //Declaration and initialization
        Scanner sc = new Scanner(System.in);
        final int SECRET = 12;
        int guess;

        //
        while (true) {
            System.out.println("Enter your guess: ");
            guess = sc.nextInt();

            if (guess != SECRET) {
                System.out.println("Wrong guess, try again");
                continue;
            }

            System.out.println("Congratulations, you guessed right");
            break;
        }
    }
}
