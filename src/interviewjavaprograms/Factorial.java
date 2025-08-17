package interviewjavaprograms;

import java.util.Scanner;

public class Factorial {
	
	public static void main(String[] args) {
		
		System.out.print("Enter a number: ");
		Scanner scanner=new Scanner(System.in);
		long num = scanner.nextLong();
		long temp=num;
		scanner.close();
		long fact=1;
		while(temp>0) {
			fact=fact*temp;
			temp=temp-1;
		}
		System.out.print("Factorial of "+num+" is : "+fact);
	}

}
