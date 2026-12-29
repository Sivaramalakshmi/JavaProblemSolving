package JavaProblemSolving.Day2;
import java.util.*;
import java.lang.*;
import java.io.*;

class Problem7
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		
		int T = sc.nextInt();
		
		
		for(int i=1;i<=T;i++){
		    long num = sc.nextInt();
		    long fact = 1;
		    
		    for(long j=1;j<=num;j++){
		        fact = fact*j;
		    }
		    System.out.println(fact);
		}

	}
}
