package looppack;

public class InfiniteWhile {

	public static void main(String[] args) {
		int i =1;
		while(true) {
			if(i==50) {
				break;
			}
			System.out.println(i);
			i++;
		}

	}

}
