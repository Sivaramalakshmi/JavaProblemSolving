package JavaProblemSolving.Day1;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Problem2
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc = new Scanner(System.in);
		
		int X = sc.nextInt();
		Double Y = sc.nextDouble();
		
		if(X%5==0 && Y>=X+0.50){
		    Y=Y-X-0.50;
		}
		System.out.printf("%.2f",Y);

	}
}
