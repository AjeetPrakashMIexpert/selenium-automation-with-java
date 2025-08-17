package interviewjavaprograms;

import java.util.Scanner;


public class PrimeNumbers {
	
	public static void main(String[] args) {
		
		System.out.print("Enter a number (greater than one): ");
		Scanner scanner=new Scanner(System.in);
		int num = scanner.nextInt();
		scanner.close();
		int flag=0;
		if(num<=1) {
			System.out.println("Enter a number greater than 1! ");
			return;
		}
		for (int i=2;i<Math.sqrt(num);i++) {//because no factor of num will be greater than its square root (unless it's num itself).
			if(num%i==0) {
				flag=1;
				break;//REMEMBER TO EXIT FOR LOOP IN JAVA WE USE BREAK NOT EXIT STATEMENT
			}
		}
		if(flag==0) {
			System.out.println(num+" is a Prime number.");
		}
		else if(flag==1) {
			System.out.println(num+" is not a Prime number.");
		}
		
	}

}
