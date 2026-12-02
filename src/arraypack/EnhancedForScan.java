package arraypack;

import java.util.Scanner;

public class EnhancedForScan {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[4];
		for(int i=0;i<4;i++) {
			System.out.println("Enter "+i+"th element:");
			arr[i] = sc.nextInt();
		}
		System.out.println();
		for(int num : arr) {
			System.out.println(num);
		}
		sc.close();

	}

}
