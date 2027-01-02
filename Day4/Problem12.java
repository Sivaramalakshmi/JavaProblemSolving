package JavaProblemSolving.Day4;
import java.util.*;

public class Problem12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
           
        System.out.println("Enter a number:");
        int n= sc.nextInt();
 
        int original = n;
        int digit;
        int square = n*n;
        int sum=0;

        while(square>0){
            digit=square%10;
            sum=sum+digit;
            square=square/10;
        }
        System.out.println(sum);


        if(original==sum){
            System.out.println("Neon Number");
        }
        else{
            System.out.println("Not a neon number");
        }
    }
    
}
