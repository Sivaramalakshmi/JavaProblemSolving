package JavaProblemSolving.Day3;
import java.util.*;

public class Problem6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no:");
        int num = sc.nextInt();
        int a= 0;
        int b= 1;
        
        for(int i=1;i<=num;i++){
            System.out.println(a+" ");
            int c = a+b;
           
            a=b;
            b=c;
        }
    }
}
