package interviewjavaprograms;

import java.util.Scanner;

public class SumOfDigits {
	
	public static void main(String[] args) {
		
		System.out.print("Enter a number: ");
		Scanner scanner=new Scanner(System.in);
		int num = scanner.nextInt();
		scanner.close();
		
		int temp=num;
		int sum=0;
		
		while(temp>0) {
			sum=sum+temp%10;
			temp=temp/10;
		}
		
		System.out.println("Sum of digits of number "+num+" is = "+sum);
	}

}


