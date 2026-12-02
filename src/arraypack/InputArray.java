package arraypack;

import java.util.Scanner;

public class InputArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int size ;
		
		System.out.println("Enter the size of the array : ");
		size = sc.nextInt();
		int[] arr = new int[size];
		for(int i=0;i<size;i++) {
			System.out.println("Enter the "+i+"th element : ");
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<size;i++) {
			System.out.println("Array:");
			System.out.println(arr[i]);
		}
		sc.close();

	}

}
