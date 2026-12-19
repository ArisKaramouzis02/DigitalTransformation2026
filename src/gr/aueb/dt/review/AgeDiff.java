package gr.aueb.dt.review;

/**
 * Assume an array of integers that contains the ages of a group of people and assume
 * 'age' is the age of a specific person.
 * Write a method that calculates and returns the difference between the age of a specific
 * person and the maximum age in the array
 */

public class AgeDiff {

    public static void main(String[] args) {

        int[] ages = {10, 20, 30, 40, 50, 60};
        int age = 30;

        System.out.println(getAgeDiff(ages, age));
    }

    public static int getAgeDiff(int[] ages, int age) {
        int maxAge = ages[0];

        for (int i = 1; i < ages.length; i++) {
            if (ages[i] > maxAge) {
                maxAge = ages[i];
            }
        }

        return maxAge - age;
    }

}
