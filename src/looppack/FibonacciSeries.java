
package looppack;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		int fib = 0;
		int a = 1;
		int b =0;
		System.out.println("Enter the limit:");
		num = sc.nextInt();
		for(int i = 1;i<=num;i++) {
			System.out.print(fib+" ");
			fib = a+b;
			b=a;
			a = fib;
			
		}
		sc.close();

	}

}
