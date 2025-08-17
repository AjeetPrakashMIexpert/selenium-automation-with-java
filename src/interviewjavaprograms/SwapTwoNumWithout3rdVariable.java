package interviewjavaprograms;


//imp logic
public class SwapTwoNumWithout3rdVariable {
	
	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		System.out.println("Before: ");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		a=a+b;//a=10+20
		b=a-b;//b=10+20-20 so now b=10
		a=a-b;//a=10+20-10 so now a=20
		System.out.println("After swapping: ");
		System.out.println("a= "+a);
		System.out.println("b= "+b);
		

	}

}
