package arraypack;

public class StringForEach {

	public static void main(String[] args) {
		String[][] names = {
				{"A","B","C","D"},{"Lilly","Kutty","Thomas","Kuttan"}
		};
		for(String[] row:names) {
			for(String col:row) {
				System.out.print(col+"  ");
			}
			System.out.println();
		}

	}

}
