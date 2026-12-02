package arraypack;

import java.util.Scanner;

public class MinMaxArray {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int size;
		System.out.println("Enter the size of an array:");
		size = sc.nextInt();
		int[] arr = new int[size];
		for(int i=0;i<size;i++) {
			System.out.println("Enter "+i+"th element:");
			arr[i]=sc.nextInt();
		}
		int min = arr[1];
		int max = arr[size-1];
		for(int i=0;i<size;i++) {
			if(arr[i]<=min) 
				min = arr[i];
			if(arr[i]>=max)
				max = arr[i];	
		}
		System.out.println("----OUTPUT----");
		System.out.println("Minimum: "+min);
		System.out.println("Maximum: "+max);
		sc.close();

	}

}
