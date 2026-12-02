package variablespack;

public class LocalVariableDemo {
	
//Use defined parameterized method
	void add(int a,int b) {
		int sum = a+b;
		System.out.println("Sum = "+sum);
	}	
	
	void sub(int x,int y) {
		int a = x;
		int b = y;
		System.out.println("Difference = "+(a-b));
	}
	
	void mul(int x,int y,int z) {
		int a = x*y*z;
		System.out.println("Product = "+a);
	}
	
	public static void main(String[] args) {
		
		LocalVariableDemo lc = new LocalVariableDemo();
		lc.add(20,50);
		lc.sub(80,55);
		lc.mul(3,4,5);
	}

}
