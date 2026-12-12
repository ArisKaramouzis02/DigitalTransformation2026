package gr.aueb.dt.ch6;

/**
 * Demonstrates the initialization of arrays in Java
 */

public class ArrayInit {

    public static void main(String[] args) {
        int[] arr1 = new int[5];                //Default values are 0
        int[] arr2 = {1, 2, 3, 4, 5};           //Unsized array initialization
        int[] arr3;
        arr3 = new int[] {6, 7, 8, 9, 10};      //Array initializer

        //Populate arr1 with values
        arr1[0] = 10;
        arr1[1] = 20;
        arr1[2] = 30;
        arr1[3] = 40;
        arr1[4] = 50;

        System.out.println("arr1[0]" + arr1[0]);

        System.out.println("The length of arr1 is " + arr1.length);
        System.out.println("The length of arr2 is " + arr2.length);
        System.out.println("The length of arr3 is " + arr3.length);

    }
}
