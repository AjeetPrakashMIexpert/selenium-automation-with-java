package interviewjavaprograms;

import java.util.Scanner;
//imp
public class PalindromeString {
	
	public static void main(String[] args) {
		System.out.print("Enter a string: ");
		Scanner scanner=new Scanner(System.in);
		String val = scanner.nextLine();
		scanner.close();
		StringBuilder s=new StringBuilder(val);
		if(val.equals(s.reverse().toString())) {//val==s.reverse().toString() don't do this else it will fail 
			//For objects (like String, Integer, etc.), == compares references (memory locations), not values.
			System.out.println(val+" is a palindromde string.");
		}
		else {
			System.out.println(val+" is NOT a palindromde string.");
		}
		
	}

}
