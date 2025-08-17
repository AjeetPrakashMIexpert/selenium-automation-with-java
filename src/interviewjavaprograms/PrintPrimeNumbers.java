package interviewjavaprograms;

import java.util.Scanner;

//print prime numbers from 1 to 50
public class PrintPrimeNumbers {
		
	public static void main(String[] args) {		
		System.out.print("Enter starting number: ");
		Scanner scanner=new Scanner(System.in);
		int start = scanner.nextInt();
		System.out.print("Enter ending number: ");
		int end = scanner.nextInt();
		scanner.close();
		
		for(int i=start;i<=end;i++) {
			if(i<=1) {
				continue;//Skips current iteration and continues with the next
			}
			boolean isPrime=true;
			for(int j=2;j<=Math.sqrt(i);j++) {
				if(i%j==0) {
					isPrime=false;
					break;
				}
			}
			if(isPrime) {
				System.out.println(i);
			}
		}
		
		
	}

}
