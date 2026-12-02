package descisionpack;

import java.util.Scanner;

public class CalcSwitch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		char operator;
		System.out.println("Enter the first number:");
		a =  sc.nextInt();
		System.out.println("Enter the second number:");
		b =  sc.nextInt();
		System.out.println("Enter an operator (+ - * /)");
		operator = sc.next().charAt(0);
		switch(operator) {
		
		case '+':
			System.out.println("Sum = "+(a+b));
			break;
		case '-':
			System.out.println("Differnce = "+(a-b));
			break;
		case '*':
			System.out.println("Product = "+(a*b));
			break;
		case '/':
			System.out.println("Quotient = "+(a/b));
			break;
		default:
			System.out.println("Wrong operator");
		}
		sc.close();
	}

}
