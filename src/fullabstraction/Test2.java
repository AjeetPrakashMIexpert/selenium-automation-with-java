package fullabstraction;

public class Test2 implements Test1{

	@Override
	public void employee() {
		System.out.println("Employee");
		
	}

	@Override
	public void student() {
		System.out.println("Student");
		
	}
	
	public static void main(String[] args) {
		Test2 a = new Test2();
		a.employee();
		a.student();
		
	}
	

}
