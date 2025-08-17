package interviewjavaprograms;

import java.util.Scanner;
//imp
public class ReverseString {
	
	public static void main(String[] args) {		
		System.out.print("Enter a string: ");
		Scanner s=new Scanner(System.in);
		String val = s.nextLine();
		s.close();
		//String reversedString="";
		StringBuilder reversedString=new StringBuilder();
		for(int i=val.length()-1;i>=0;i--) {
			//reversedString=reversedString+val.charAt(i);----don't do this as every time you + it creates a new object in memory so inefficient
			reversedString.append(val.charAt(i));
		}
		System.out.println("Reversed string is: "+reversedString);
	}

}


//Scanner.next() reads only a single word, not the full line.
//If you input Hello World, it will only read Hello
//
//Fix: Use s.nextLine() instead of s.next()
