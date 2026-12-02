package operatorspack;
import java.util.Scanner;

public class LargestNumber {

	public static void main(String[] args) {
		
		String result;
		Scanner scanner = new Scanner(System.in);
		int numOne = 0;
		int numTwo = 0;
		int numThree = 0;
		System.out.println("Enter first number:");
		numOne = scanner.nextInt();
		System.out.println("Enter second number:");
		numTwo = scanner.nextInt();
		System.out.println("Enter third number:");
		numThree = scanner.nextInt();
		
		result = (numOne>numTwo) ? (numOne>numThree)?
				"numOne is greater":"numThree is greater" :
					(numTwo>numThree)? "numTwo is greater":"numThree is greater" ;
		System.out.println(result);
		scanner.close();
	}
}
