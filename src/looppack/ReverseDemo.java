package looppack;

import java.util.Scanner;

public class ReverseDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		int temp;
		int rev = 0;
		
		System.out.println("Enter the number to be reversed:");
		num = sc.nextInt();
		temp = num;
		while(num>0) {
			int digit = num%10;
			rev = rev * 10 + digit;
			num = num/10;
		}
		System.out.println("Reverse of "+temp+" = "+rev);
		sc.close();

	}

}
