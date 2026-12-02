package looppack;

public class StarPattern {

	public static void main(String[] args) {
		for(int i = 1 ; i<=4 ; i++) {     // Number of rows
			for(int j = 1 ; j<=i ; j++) {     // Number of column
				System.out.print("* ");
			}
			System.out.println();
		}


	}

}
