package interviewjavaprograms;

import java.util.Scanner;

public class CountEvenNumbers {
	
	public static void main(String[] args) {

		System.out.print("Enter starting value: ");
		Scanner scanner=new Scanner(System.in);
		int start = scanner.nextInt();
		System.out.print("Enter ending value: ");
		int end = scanner.nextInt();
		int count=0;
		for (int i=start;i<=end;i++) {
			if(i%2==0) {
				count=count+1;
			}
		}
		System.out.println("Total number of even numbers from "+start+" to "+end+" is = "+count);
		scanner.close();
	}


}
