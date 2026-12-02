package descisionpack;

import java.util.Scanner;

public class ElseIfDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;
		System.out.println("Enter your age:");
		age = sc.nextInt();
		
		if(age>=60) {
			System.out.println("You are eligible to take covisheild.");
		}
		else if(age>=40&&age<60) {
			System.out.println("You are eigible for covaccine.");
		}
		else if(age>=18&&age<40) {
			System.out.println("You are eigible for pfizer.");
		}
		else if(age>=12&&age<18) {
			System.out.println("You are eigible for sputnik V.");
		}
		else {
			System.out.println("Not allowed to take covid vaccine.");
		}
		sc.close();

	}

}
