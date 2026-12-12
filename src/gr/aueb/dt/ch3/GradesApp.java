package gr.aueb.dt.ch3;


import java.util.Scanner;

/**
 * The user inserts the sum of grades in a series of modules
 * and also the count of modules, and the program calculates
 * the avg, and then based on the average outputs gives the
 * following feedback: 9-10 excellent, 7-8 is very good,
 * 5-6 is good and <5 is fail
 * The valid range of grades is between 0-10
 */

public class GradesApp {

    public static void main(String[] args) {

        //Declaration and Initialization
        Scanner sc = new Scanner(System.in);
        int sumOfGrades;
        int modulesCount;
        int average;

        while (true) {
            System.out.println("Type the sum of grades");
            sumOfGrades = sc.nextInt();

            System.out.println("Type the number of modules");
            modulesCount = sc.nextInt();

            if (modulesCount <= 0) {
                System.out.println("Number of modules must be greater than 0");
                continue;
            }

            if (sumOfGrades < 0 || sumOfGrades > modulesCount * 10) {
                System.out.println("Invalid sum. Grades must be between 0 and 10");
                continue;
            }

            average = (int) sumOfGrades / modulesCount;
            System.out.println("Average is " + average);

            if (average >= 9) {
                System.out.println("Excellent");
            } else if (average >= 7) {
                System.out.println("Very good");
            } else if (average >= 5) {
                System.out.println("Good");
            } else {
                System.out.println("Fail");
            }

            break;
        }
    }
}