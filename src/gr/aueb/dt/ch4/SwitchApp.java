package gr.aueb.dt.ch4;

import java.util.Scanner;

/**
 * We present to the user a menu and we
 * ask the user to select an option and based on
 * user's option we provide feedback
 */

public class SwitchApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;
        final int EXIT = 5;

        do {
            System.out.println("Select one of the following options: ");
            System.out.println("1. Profile view");
            System.out.println("2. Profile edit");
            System.out.println("3. Settings");
            System.out.println("4. Help / Support");
            System.out.println("5. Exit");

            choice = sc.nextInt();
//
//            switch (choice) {
//                case 1:
//                    System.out.println("Profile view");
//                    break;
//                    case 2:
//                        System.out.println("Profile edit");
//                        break;
//                        case 3:
//                            System.out.println("Settings");
//                            break;
//                            case 4:
//                                System.out.println("Help / Support");
//                                break;
//                                case 5:
//                                    System.out.println("Exit");
//                                    break;
//                default:
//                    System.out.println("Invalid choice");
//                    break;
//            }


            // Arrow syntax, no break needed
            switch (choice) {
                case 1 -> System.out.println("Profile view");
                case 2 -> System.out.println("Profile edit");
                case 3 -> System.out.println("Settings");
                case 4 -> System.out.println("Help / Support");
                case 5 -> System.out.println("Exit");
                case 6 -> System.out.println("Invalid choice");
            }

        }
            while (choice != EXIT) ;
    }
}
