package interviewjavaprograms;

import java.util.Scanner;
//imp
public class PalindromeStringWithoutInbuiltFunction {
	
	public static void main(String[] args) {
		System.out.print("Enter a string: ");
		Scanner scanner=new Scanner(System.in);
		String val = scanner.nextLine();
		scanner.close();
		StringBuilder reversedString=new StringBuilder();
		for(int i=val.length()-1;i>=0;i--) {
			//reversedString=reversedString.append(val.charAt(i));------reassignement not needed below line is more right
			reversedString.append(val.charAt(i));
		}
		if(val.equals(reversedString.toString())) {
			System.out.println(val+" is a palindromde string.");
		}
		else {
			System.out.println(val+" is NOT a palindromde string.");
		}
		
	}

}
