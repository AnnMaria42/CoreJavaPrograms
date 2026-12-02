package arraypack;

import java.util.Scanner;

public class ForEachString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] names = new String[5];
		System.out.println("Enter the names:");
		for(int i=0;i<5;i++) {
			names[i] = sc.nextLine();
		}
		System.out.println();
		for(String name : names) {
			System.out.println(name);
		}
		sc.close();

	}

}
