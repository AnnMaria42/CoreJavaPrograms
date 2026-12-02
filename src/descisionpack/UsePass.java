package descisionpack;

import java.util.Scanner;

public class UsePass {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int name = 12345;
		int pass = 67890;
		int otp = 444;
		int uOtp;
		int uName;
		int uPass;
		System.out.println("-----LOGIN-----");
		System.out.println("Enter your user name:");
		uName = sc.nextInt();
		System.out.println("Enter your password:");
		uPass = sc.nextInt();
		if(uName == name && uPass == pass) {
			System.out.println("Enter the OTP:");
			uOtp = sc.nextInt();
			if(uOtp == otp) {
				System.out.println("LOGIN SUCCESSFULL");
			}
			else {
				System.out.println("Wrong otp.");
			}
		}
		else {
			System.out.println("Invalid user name or password.");
		}
		sc.close();

	}

}
