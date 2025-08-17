package interviewjavaprograms;

import java.util.Scanner;

public class PalindromeNumber {
	
	public static void main(String [] args) {
		
		System.out.println("Enter any number to check if it's a pallindrome number");
		Scanner scanner=new Scanner(System.in);
		int originalNum = scanner.nextInt();
		int num=originalNum;
		int revNum=0;
		while(num>0) {
			revNum=revNum*10+num%10;
			num=num/10;
			
		}
		if(revNum==originalNum) {
			System.out.println(originalNum+" is a Pallindrome number");
		}
		else if(revNum!=originalNum) {
			System.out.println(originalNum+" is NOT a Pallindrome number");
		}
		
		scanner.close();
		
	}

}
