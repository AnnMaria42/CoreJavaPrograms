package looppack;

import java.util.Scanner;

public class MultiDemo {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int start;
		int end;
		int no;
		int x;
		int result;
		
		System.out.println("Enter the start:");
		start = sc.nextInt();
		System.out.println("Enter the end:");
		end = sc.nextInt();
		System.out.println("Enter the number:");
		no = sc.nextInt();
		
		x = start;
		
		while(x<=end) {
			result = x*no;
			System.out.println(x+" * "+no+" = "+result);
			x++;
		}
		sc.close();
	}
}
