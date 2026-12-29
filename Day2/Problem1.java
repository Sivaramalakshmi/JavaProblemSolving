package JavaProblemSolving.Day2;

import java.util.*;
import java.lang.*;
import java.io.*;

class Problem1
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner (System.in);
		
		int T = sc.nextInt();
		
		for(int i=1;i<=T;i++){
		    int n = sc.nextInt();
		    
		    int sum = 0;
		    int digit = n%10;
		    
		    while(n>=10){
		        n=n/10;
		    }
		    sum = sum+digit+n;
		    System.out.println(sum);
		}

	}
}
