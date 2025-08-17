package multipleinheritance;

public class Child implements Mom,Dad {

	@Override
	public void eyebrow() {
		System.out.println("Child's eyebrow is like dad");		
	}

	@Override
	public void kamar() {
		System.out.println("Child's kamar is like dad");		
	}

	@Override
	public void color() {
		System.out.println("Child's color is like mom");		
	}

	@Override
	public void nose() {
		System.out.println("Child's nose is like mom");		
	}
	
	public static void main(String[] args) {
		Child a= new Child();
		a.eyebrow();
		a.kamar();
		a.color();
		a.nose();
	}

}
