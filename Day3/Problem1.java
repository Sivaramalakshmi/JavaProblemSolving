package JavaProblemSolving.Day3;
import java.util.*;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of items:");
        int no = sc.nextInt();

        System.out.println("Enter heating time of single item:");
        float ht = sc.nextFloat();

        if(no == 1){
            System.out.println(ht);
        }

        else if(no == 2){
            // float htf=ht*50/100;
            // ht = ht+htf;
            // System.out.println(ht);
            System.out.println(ht+(ht*50/100));

            // System.out.println (ht = ht/2 + ht);
        }
        else if(no ==3){
            System.out.println(2*ht);
        }
        else{
            System.out.println("Not recommended");
        }


    }
    
}
