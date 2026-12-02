package descisionpack;

import java.util.Scanner;

public class VowelSwitch {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char letter;
		
		System.out.println("Enter an alphabet:");
		letter = sc.next().charAt(0);
		switch(letter) {
		
		case 'a', 'A':
			System.out.println("Vowel");
			break;
		case 'e','E':
			System.out.println("Vowel");
			break;
		case 'i','I':
			System.out.println("Vowel");
			break;
		case 'o','O':
			System.out.println("Vowel");
			break;
		case 'u','U':
			System.out.println("Vowel");
			break;
		default:
			System.out.println("Not a vowel");
		}
		sc.close();

	}

}
