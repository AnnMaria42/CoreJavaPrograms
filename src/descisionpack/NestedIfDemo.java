package descisionpack;

import java.util.Scanner;

public class NestedIfDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;
		char gender;
		System.out.println("Enter you age:");
		age = sc.nextInt();
		if(age>18) {
			System.out.println("Enter your gender as F or M:");
			gender = sc.next().charAt(0);
			if(gender=='m'||gender == 'M') {
				System.out.println("Covisheild");
			}
			else if(gender=='f'||gender == 'F') {
				System.out.println("Covaccine");
			}
		}
		else {
			System.out.println("No vaccine!");
		}
		sc.close();

	}

}
