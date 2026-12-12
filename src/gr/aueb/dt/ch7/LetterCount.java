package gr.aueb.dt.ch7;

import java.util.Scanner;

/**
 * This app counts the number of letters in a string
 */

public class LetterCount {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s;
        char letter;
        int count;

    }

    public static int getLetterCount(String s, char letter){
        int count = 0;

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == letter){
                count++;
            }
        }
        return count;
    }
}
