package interviewjavaprograms;

import java.util.Scanner;

public class ReverseNumber {
	
	public static void main(String [] args) {
		
		System.out.println("Enter a number to reverse");
		Scanner scanner=new Scanner(System.in);
		int num = scanner.nextInt();
		int revnum=0;
		while(num>0) {
			revnum=revnum*10+num%10;
			num=num/10;			
		}
		System.out.println("The reversed number is : "+revnum);
		scanner.close();	
	}

}
