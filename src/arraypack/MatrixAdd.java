package arraypack;

public class MatrixAdd {

	public static void main(String[] args) {
		int[][] arrOne = {
				{1,2},{3,4}
		};
		int[][] arrTwo = {
				{3,4},{5,6}
		};
		int sum[][]=new int[2][2];
		System.out.println("Addition");
		for(int r=0;r<2;r++) {
			for(int c=0;c<2;c++) {
				sum[r][c]=arrOne[r][c]+arrTwo[r][c];
				System.out.print(sum[r][c]+"\t");
			}
			System.out.println();
		}
		
	}

}
