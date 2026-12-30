package JavaProblemSolving.Day3;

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
		    int num = sc.nextInt();
		    
		    if(num == 1){
		        System.out.println("no");
		    }
		    
		    
		    if(num>=2){
		        int count = 0;
		        
		        for(int j=1;j<=num;j++){
		            if(num%j==0){
		                count+=1;
		            }
		        }
		        if(count == 2){
		            System.out.println("yes");
		        }
		        else{
		            System.out.println("no");
		        }
		    }
		        
		}

	}
}
