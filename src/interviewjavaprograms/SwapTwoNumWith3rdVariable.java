package interviewjavaprograms;

import java.util.Scanner;

public class SwapTwoNumWith3rdVariable {
	
	public static void main(String[] args) {		
		
		Scanner scanner=new Scanner(System.in);
		System.out.print("Enter First number: ");
		int a=scanner.nextInt();
		System.out.print("Enter Second number: ");
		int b=scanner.nextInt();
		scanner.close();
		System.out.println("Before: ");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		int c=0;		
		c=a;
		a=b;
		b=c;
		System.out.println("After swapping: ");
		System.out.println("a= "+a);
		System.out.println("b= "+b);		
	}

}
