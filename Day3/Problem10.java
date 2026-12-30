package JavaProblemSolving.Day3;
import java.util.Scanner;

public class Problem10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     
        System.out.println("Enter the value of a: ");
        int a  = sc.nextInt();
        
        System.out.println("Enter the value of b: ");
        int b  = sc.nextInt();

        int gcd = 1;

        for(int i=1;i<=a && i<=b;i++){
            if(a%i==0 && b%i ==0){
                gcd = i;
            }
        }
        System.out.println(gcd);
        
        int lcm = 1;

        for(int i=1;i<=a*b;i++){
            if(i%a==0 && i%b ==0){
                lcm = i;
                break;
            }
        }
        System.out.println(lcm);

        
    }
}
