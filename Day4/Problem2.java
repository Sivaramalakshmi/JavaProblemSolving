package JavaProblemSolving.Day4;

import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of terms:");
        int n = sc.nextInt();

        long num = 2;

        for (int i = 1; i <= n; i++) {

            System.out.print(num + " ");

            num = (num * num) - 1;
        }

        sc.close();
    }
}
