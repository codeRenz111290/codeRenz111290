

package Chap3;

import java.util.Scanner;

public class IgnoringSpecificInputinUserInputLoops {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i<5; i++ ){
            System.out.println("Enter a positive number:");
            int num = scanner.nextInt();

            if (num < 0){
                System.out.println("Negative numbers are not allowed, skipped..");
                continue;
            }
            System.out.println("You Entered : " + num);
        }
    }
}
