package arraypack;

public class MultiDimForEach {

	public static void main(String[] args) {
		int[][] arr = {
				{1,2,3,6},{7,8,9,10}
		};
		for(int[] rowVal:arr) {
			for(int colVal:rowVal) {
				System.out.print(colVal+"  ");
			}
			System.out.println();
		}

	}

}
