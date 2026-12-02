package looppack;

import java.util.Scanner;

public class AtmDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int balance = 100000;
		int choice;
		
		do {
			System.out.println("------ATM MENU------");
			System.out.println("1 : CHECK BALANCE");
			System.out.println("2 : WITHDRAW");
			System.out.println("3 : EXIT");
			choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:
				System.out.println("Balance : "+balance);
				break;
			case 2:
				System.out.println("Enter the amount to be withdrawn:");
				int amount ;
				amount = sc.nextInt();
				balance -= amount;
				System.out.println("Remaining balance : "+balance);
				break;
			case 3:
				System.out.println("Exiting...");
				System.exit(0);
			default:
				System.out.println("Wrong choice!");
			}
			
		}while(true);

	}

}
