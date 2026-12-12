package gr.aueb.dt.ch4;

/**
 * Use the for control structure
 * to the following cases
 */

public class StarsApp {

    public static void main(String[] args) {


        //print 10 horizontal stars
        for (int i = 1; i <= 10; i++) {
            System.out.print("*");
        }

        //print 100 vertical stars
        for (int i = 1; i <= 100; i++) {
            System.out.println("*");
        }

        //print 10 rows with 10 stars in each row
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //print stars in an increasing order for 10 rows starting with 1
        // So 1 star = 1st row, 2 stars = 2nd row
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //print stars in an decreasing order for 10 rows starting with 10
        // So 10 star = 1st row, 9 stars = 2nd row
        for (int i = 10; i >= 1; i--) {
            for (int j = i; j <= 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
