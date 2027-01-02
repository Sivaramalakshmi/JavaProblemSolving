package JavaProblemSolving.Day4;
import java.util.Scanner;

public class Problem9 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();

        int n1=n/2;

        for(int i=-n1;i<=n1;i++){
            int t;

            if(i<0){
                t=(-1)*i;
            }
            else{
                t=i;
            }

            for(int j=1;j<=t;j++){
                System.out.print(" ");
            }

            for(int j=1;j<=2*(n1-t)+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
