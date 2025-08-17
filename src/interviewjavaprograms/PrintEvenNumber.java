package interviewjavaprograms;

import java.util.Scanner;

public class PrintEvenNumber {
	
	public static void main(String[] args) {
		
		System.out.print("Enter starting number: ");
		Scanner scanner=new Scanner(System.in);
		int start = scanner.nextInt();
		System.out.print("Enter ending number: ");
		int end = scanner.nextInt();
		for(int i=start;i<=end;i++) {
			if(i%2==0) {
				System.out.println(i);
			}
		}
		
		scanner.close();
		
		
	}

}
