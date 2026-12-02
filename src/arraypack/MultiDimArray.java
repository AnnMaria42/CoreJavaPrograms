package arraypack;

public class MultiDimArray {

	public static void main(String[] args) {
		String[][] names = {
				{"Mr","Mrs","Ms"},
				{"Arun","Priya"}
		};
		System.out.println(names[0][0] + ". "+names[1][0]);
		System.out.println(names[0][1] +". "+ names[1][1]);
		System.out.println(names[0][2] + ". "+names[1][1]);
		
		for(int r=0;r<2;r++) {
			for(int c=0;c<3;c++) {
				System.out.print(names[r][c]+" ");
			}
			System.out.println();
		}
	}

}
