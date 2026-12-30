package JavaProblemSolving.Day3;

import java.util.*;
import java.lang.*;
import java.io.*;

class Problem9
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int T = sc.nextInt();
		
		for(int i=1;i<=T;i++){
		    int num = sc.nextInt();
		    
		    int digit;
		    int count = 0;
		    
		    while(num>=4){
		        digit = num%10;
		        
		        if(digit == 4){
		            count+=1;
		        }
		        
		        num = num/10;
		    }
		    System.out.println(count);
		}

	}
}
