package arraypack;

import java.util.Scanner;

public class EvenArray {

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
		System.out.println(" Even Array:");
		for(int i=0;i<size;i++) {
			
			if(arr[i]%2==0)
				System.out.println(arr[i]);
			
		}
		sc.close();

	}

}
