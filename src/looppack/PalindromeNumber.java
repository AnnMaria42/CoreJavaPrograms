package looppack;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		int rev=0;
		System.out.println("Enter a number:");
		num = sc.nextInt();
		int realNum = num;
		while(num!=0) {
			int d = num%10;
			rev=rev*10+d;
			num/=10;
		} 
		if(realNum==rev)
			System.out.println(realNum+" is a palindrome");
		else
			System.out.println(realNum+" is not a palindrome");
		sc.close();

	}

}

