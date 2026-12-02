package looppack;

public class InvStar {

	public static void main(String[] args) {
		for(int i = 4 ; i>=1 ; i--) {     // Number of rows
			for(int j = 1 ; j<=i ; j++) {     // Number of column
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
