package operatorspack;

public class AssignmentDemo {

	public static void main(String[] args) {
		
		int no = 4;
		int num;
		num = no;
		System.out.println("num using = operator -> "+num);
		
		System.out.println("num+=no -> "+(num+=no));
		System.out.println("num+=2 -> "+(num+=2));
		
		System.out.println("num-=1 -> "+(num-=1));
		System.out.println("num*=7 -> "+(num*=7));
		System.out.println("num/=3 -> "+(num/=3));
		System.out.println("num%=2 -> "+(num%=2));

	}

}
