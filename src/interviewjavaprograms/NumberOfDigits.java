package interviewjavaprograms;

import java.util.Scanner;

public class NumberOfDigits {
	
public static void main(String [] args) {
		
		System.out.println("Enter a number");
		Scanner scanner=new Scanner(System.in);
		long num = scanner.nextInt();
		int count=0;
		
		while(num>0) {
			count=count+1;
			num=num/10;			
		}
		System.out.println(count);
		scanner.close();	
	}

}
