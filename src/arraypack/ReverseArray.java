package arraypack;

import java.util.Scanner;

public class ReverseArray {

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
		int a = 0;
		int b = size-1;
		while(a<=b) {
			int temp = arr[a];
			arr[a]=arr[b];
			arr[b]=temp;
			a++;
			b--;
		}
		System.out.println("REVERSE OF THIS ARRY:");
		for(int i=0;i<size;i++) {
			System.out.print(arr[i]+"  ");
		}
		System.out.println();
		sc.close();

	}

}
