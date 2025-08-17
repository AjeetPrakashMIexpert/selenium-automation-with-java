package interviewjavaprograms;

import java.util.Scanner;

public class PrintOddNumbers {
	
	public static void main(String[] args) {
		System.out.println("This program prints odd number between starting and ending value you enter.");
		System.out.println("Input starting number: ");
		Scanner scanner=new Scanner(System.in);
		int start = scanner.nextInt();
		System.out.println("Input ending number: ");
		
		int end = scanner.nextInt();
		for(int i= start;i<=end;i++) {//for loop ke andar comma nhi semicolon diya jaata hai in java program
			if(i%2!=0) {
				System.out.println(i);
			}
		}
	    
		scanner.close();
		
	}

}
