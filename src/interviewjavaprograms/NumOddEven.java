package interviewjavaprograms;

import java.util.Scanner;

public class NumOddEven {
	
	
	
	public static void main(String[] args) {
		
		Scanner scanner=new Scanner(System.in);//to get input from user
		System.out.print("Enter a number");//print is used not println as after printing i want to continue in same line1111
		int a = scanner.nextInt();
		
		if (a%2==0) {
			System.out.println(a+" is Even");
			
		} else {
			System.out.println(a+" is Odd");

		}
		
		scanner.close();//closing scanner
		}
	
	    
		
		
	}

