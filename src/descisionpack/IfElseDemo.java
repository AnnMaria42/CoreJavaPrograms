package descisionpack;

import java.util.Scanner;

public class IfElseDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int age;
		System.out.println("Enter your age:");
		age = sc.nextInt();
		if(age>=18) {
			System.out.println("Eligible for covishield");
		}
		else {
			System.out.println("Eligible for covaccine");
		}
		sc.close();

	}

}
