package JavaProblemSolving.Day2;
import java.util.*;

public class Problem11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float a = sc.nextFloat();
        float b = sc.nextFloat();

        int discount = 10;

        float total_price  =a+b;
        System.out.println(total_price );

        float dicount_amount = (total_price*discount)/100;
        float discounted_price = total_price - dicount_amount;
        System.out.println(discounted_price);

        float amount_saved = total_price - discounted_price;
        System.out.println(amount_saved); 
    }
}
