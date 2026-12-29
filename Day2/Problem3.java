package JavaProblemSolving.Day2;
import java.util.*;
import java.lang.*;
import java.io.*;

class Problem3
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes 
		Scanner sc = new Scanner(System.in);
		
		int T = sc.nextInt();
		
		for(int i=1;i<=T;i++){
		    int n = sc.nextInt();
		    
		    int rev = 0;
		    
		    while(n>0){
		        int last_digit = n%10;
		        rev = rev*10+last_digit;
		        n = n/10;
		        
		    }
		    System.out.println(rev);
		    
		}

	}
}
