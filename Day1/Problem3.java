package JavaProblemSolving.Day1;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Problem3
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner scanner = new Scanner(System.in);
		
		int T = scanner.nextInt();
		
		for(int i=1;i<=T;i++){
		    int A = scanner.nextInt();
		    int B = scanner.nextInt();
		    
		    if(A>B){
		        System.out.println(">");
		    }
		    else if(A<B){
		        System.out.println("<");
		    }
		    else{
		        System.out.println("=");
		    }
		}

	}
}

