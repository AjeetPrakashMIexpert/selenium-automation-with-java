package interviewjavaprograms;

import java.util.Scanner;

public class SumEvenNumbers {
	
	public static void main(String[] args) {
		
		
		System.out.print("Enter start value: ");
		Scanner scanner=new Scanner(System.in);
		int start = scanner.nextInt();
		System.out.print("Enter end value: ");
		int end = scanner.nextInt();
		int sum=0;
		for (int i=start;i<=end;i++) {
			if(i%2==0) {
				sum=sum+i;
			}
		}
		System.out.println("Sum of even numbers between "+start+" and "+end+" is = "+sum);
		scanner.close();
	}

}
