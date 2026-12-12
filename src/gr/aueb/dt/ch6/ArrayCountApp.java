package gr.aueb.dt.ch6;

/**
 * Counts the occurrences of a specific value in an array
 * For example, given the array {1, 2, 3, 8, 5, 3, 2, 5} and the value 5,
 * the count would be 2 since the value 5 appears twice in the array
 */

public class ArrayCountApp {

    public static void main(String[] args) {

    }

    public static int getCount(int[] arr, int value){
        int count = 0;

        for (int elem : arr) {
            if (elem == value) count++;
        }
        return count;
    }
}
