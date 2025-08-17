package interviewjavaprograms;

import java.util.Scanner;

public class ArmStrongNumber {
	
	public static int powN(int base, int num) {
		int val=1;
		for(int i=0;i<num;i++) {
			val=val*base;
		}
		return val;
	}
	
	
	public static int digitsCount(int num) {
		int temp=num;
		int count=0;
		while(temp>0) {
			count=count+1;
			temp=temp/10;
		}
		return count;
	}
	
	public static void main(String[] args) {
		
		System.out.print("Enter a number:  ");
		Scanner scanner=new Scanner(System.in);
		int num = scanner.nextInt();
		scanner.close();
		
		int temp = num;		
		int sum=0;
		int digit=0;
		int n=0;
		
		n=digitsCount(num);
		
		while(temp>0) {
			digit=temp%10;			
			sum=sum+ powN(digit,n);
			temp=temp/10;
		}
		
		if(sum==num) {
			System.out.println(num+" is an Armstrong number.");
		}
		else {
			System.out.println(num+" is NOT an Armstrong number.");
		}
		
		
	}

}
