package gr.aueb.dt.ch6;

/**
 * Searches for an element in an array using
 * linear search and binary search algorithms
 */

public class ArraySearch {

    public static void main(String[] args) {

    }

    public static int getPositionI(int[] arr, int value){
        if (arr == null) return -1;

        for (int i = 0; i < arr.length; i++){
            if (arr[i] == value) {
                return i;
            }
        }
        return -1;
    }
}
