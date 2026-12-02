package arraypack;

import java.util.Scanner;

public class MultiScann {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int row;
		int coloumn;
		int[][] arr;
		System.out.println("Enter the Row size");
		row = sc.nextInt();
		
		System.out.println("Enter the Coloumn size");
		coloumn = sc.nextInt();
		arr = new int[row][coloumn];
		for(int r=0;r<row;r++) {
			for(int c=0;c<coloumn;c++) {
				System.out.println("Enter ["+r+"]"+"["+c+"]");
				arr[r][c]=sc.nextInt();
			}
		}
		System.out.println("ELEMENTS:");
		for(int r=0;r<row;r++) {
			for(int c=0;c<coloumn;c++) {
				System.out.print(arr[r][c]+"\t");
			}
			System.out.println();
		}
		sc.close();

	}

}
