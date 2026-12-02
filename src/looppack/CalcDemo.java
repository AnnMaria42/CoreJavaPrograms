package looppack;

import java.util.Scanner;

public class CalcDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int choice;
		int a;
		int b;
		char c;
		System.out.println("Enter the first number:");
		a = sc.nextInt();
		System.out.println("Enter the second number:");
		b = sc.nextInt();
		
		do {
			System.out.println("------CALCULATOR------");
			System.out.println("1 : ADDITION");
			System.out.println("2 : SUBTRACTION ");
			System.out.println("3 : MULTIPLICATION");
			System.out.println("4 : DIVISION");
			choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				System.out.println("Sum : "+(a+b));
				break;
			case 2:
				System.out.println("Difference : "+(a-b));
				break;
			case 3:
				System.out.println("Product : "+(a*b));
				break;
			case 4:
				System.out.println("Quotient : "+(a/b));
				break;
			default:
				System.out.println("Wrong choice!");
				
			}
			System.out.println("Do you want to continue ?(y/n)");
			c = sc.next().charAt(0);
			
		}while(c == 'y' || c == 'Y');
		sc.close();
	}

}
