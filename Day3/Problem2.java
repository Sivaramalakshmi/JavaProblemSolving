package JavaProblemSolving.Day3;
import java.util.Scanner;
public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the month(in no):");
        int month = sc.nextInt();

        System.out.println("Enter rent:");
        float rent= sc.nextFloat();

        System.out.println("Enter No of days:");
        int days = sc.nextInt();

        float rent_amount = rent*days;

        // if(month>=1 && month<=12){
        //     if(month == 4 || month ==5 || month==6 || month==11 || month==12){
        //         System.out.printf("Hotel Tariff is:%.2f",rent_amount+(rent_amount*20/100));
        //     }
        //     else{
        //         System.out.printf("Hotel Tariff is:%.2f",rent_amount);
        //     }

        // }
        // else{
        //     System.out.println("Not a valid month");
        // }

        switch(month){
            case 4:
            case 5:
            case 6:
            case 11:
            case 12:
                System.out.printf("Hotel Tariff is:%.2f",rent_amount+(rent_amount*20/100));
                break;
            case 1:
            case 2:
            case 3:
            case 7:
            case 8:
            case 9:
            case 10:
                System.out.printf("Hotel Tariff is:%.2f",rent_amount);
                break;
            default:
                System.out.println("Invalid");
        }

        



    }
}
