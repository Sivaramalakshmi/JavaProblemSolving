package JavaProblemSolving.Day4;

import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int n1 = n / 2;

        // Upper half
        for (int i = 1; i <= n1; i++) {

            for (int j = 1; j <= n1 - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half
        for (int i = n1 - 1; i >= 1; i--) {

            for (int j = 1; j <= n1 - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}