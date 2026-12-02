package looppack;

public class ForExample {

	public static void main(String[] args) {
		
		/*for(int i =0;i<=10;i++) {
			System.out.println(i);
		}*/   // 1.simple for loop
		
		/*int i =1;
		for(;i<=10;i++) {
			System.out.println(i);
		}*/   // 2.Initialization outside
		
		for(int i =1;;i++) {
			if(i>10)
				break;
			System.out.println(i);
		}

	}

}
