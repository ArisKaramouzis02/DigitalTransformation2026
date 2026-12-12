package gr.aueb.dt.ch6;

/**
 * Symmetric is an array that is the same
 * when read forwards and backwards
 *
 * For example, the array {1, 2, 3, 2, 1} is symmetric
 * Also, {1, 2, 3, 3, 2, 1}
 */

public class ArraySymmetric {

    public static void main(String[] args) {

    }

    public static boolean isSymmetric(int[] arr){

        for (int i = 0, j = arr.length -1; i < j; i++, j++){
            if (arr[i] != arr[j]){
                return false;               //Early exit if a mismatch is found
            }
        }
        return true;
    }
}
