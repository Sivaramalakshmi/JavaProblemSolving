package JavaProblemSolving.Day1;

import java.util.*;
import java.lang.*;
import java.io.*;

class Problem8
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int T = sc.nextInt();
		
		for(int i=1;i<=T;i++){
		    int A = sc.nextInt();
		    int B = sc.nextInt();
		    int C = sc.nextInt();
		    
		    if(A>=B && A<=C || A>=C && A<=B){
		        System.out.println(A);
		    }
		    
		     else if(B>=C && B<=A || B>=A && B<=C){
		        System.out.println(B);
		    }
		    else{
		        System.out.println(C);
		    }
		}

	}
}

