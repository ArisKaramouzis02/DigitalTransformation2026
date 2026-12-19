package gr.aueb.dt.ch8;

import java.util.Scanner;

/**
 * Assume that our bank app provides only one service,
 * the deposit service. The user can deposit money to his/her account
 * The user tries can deposit only positive amount of money. If the user
 * tries to deposit a negative amount of money, the app should throw an exception
 */

public class BankApp {

    static double balance = 0.0;        //So it's visible in every method

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = 0.0;

        try {
        System.out.println("Please enter the amount you would like to deposit:");
        amount = sc.nextDouble();

        deposit(amount);
    } catch (Exception e) {
            System.out.println("Sorry, that deposit transaction can't be completed. ");
        }
    }

    public static void deposit(double amount) throws Exception {        // Exception declared here (propagation mechanism)
        try {
            if (amount < 0) {
                throw new Exception("Amount must be positive");     // Whenever we throw an exception, we have to declare it in the method
            }

            balance = balance + amount;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            throw ex;       //Re-throw the exception to the caller
        }
    }
}