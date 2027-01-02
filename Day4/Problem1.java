package JavaProblemSolving.Day4;
import java.util.*;

import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of terms");
        int n = sc.nextInt();

        int num=4;

        for(int i=1;i<=n;i++){
            System.out.print(num+" ");
            num = num+(i*i);
        }

    

        sc.close();
    }
}