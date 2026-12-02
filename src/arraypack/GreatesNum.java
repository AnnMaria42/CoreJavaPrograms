package arraypack;

import java.util.Scanner;

public class GreatesNum {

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
		System.out.println("Greatest element :");
		int largest = arr[0];
		for(int i=0;i<size;i++) {
			if(arr[i]>=largest)
				largest = arr[i];
		}
		System.out.println(largest);
		sc.close();


	}

}
