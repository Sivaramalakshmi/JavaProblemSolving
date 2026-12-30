package JavaProblemSolving.Day3;
import java.util.*;

public class Problem3 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no of rows:");
        int row = sc.nextInt();

        System.out.println("Enter no columns:");
        int column = sc.nextInt();

        System.out.println("Enter no of the tree:");
        int tree = sc.nextInt();

     
        
        if(tree>column*2 && tree<=column*3 || tree%column == tree-2){
            System.out.println("Not a mango tree");
        }
    
        else{
            System.out.println("Not a mango tree");
        }
  
    }
}
