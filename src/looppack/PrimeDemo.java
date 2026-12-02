
package looppack;

import java.util.Scanner;

public class PrimeDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		int count = 0;
		System.out.println("Enter a positive integer:");
		num = sc.nextInt();
		for(int i=1;i<=num;i++) {
			if(num%i==0)
				count++;
		}
		if(count==2)
			System.out.println("PRIME NUMBER");
		else
			System.out.println("NOT A PRIME NUMBER");
		
		sc.close();
	}

}
