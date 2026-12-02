package methodpack;

public class MethodDemo {
	void show() {
		System.out.println("Show");
	}
	String display() {
		return "Hello you are in Display";
	}
	void add(int a,int b,int c) {
		System.out.println("Sum in add: "+(a+b+c));
	}
	double sum(int a,int b) {
		return a+b;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodDemo demo = new MethodDemo();
		demo.show();
		System.out.println(demo.display());
		demo.add(1, 8, 35);
		double sum = demo.sum(90, 67);
		System.out.println("Sum in sum method : "+sum);
	}

}
