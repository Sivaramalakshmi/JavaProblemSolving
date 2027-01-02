package JavaProblemSolving.Day4;
import java.util.*;

public class Problem11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        int original =n;
        int digit;
        int cube = 1;
        int sum=0;

        while(n>0){
            digit = n%10;
            cube = digit*digit*digit;
            sum =sum+cube;
            n=n/10;

        }

        System.out.println(sum);

        if(original==sum){
            System.out.println("Armstrong number");
        }
        else{
            System.out.println("Not an Armstrong number");
        }
    }
}
