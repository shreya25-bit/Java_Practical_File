package practicals;

import java.util.Scanner;

public class Digital_Wallet_Menu {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		double balance = 5000;

		// Display menu
		System.out.println("===== DIGITAL WALLET =====");
		System.out.println("1. Check Balance");
		System.out.println("2. Add Money");
		System.out.println("3. Send Money");
		System.out.print("Enter Your Choice: ");

		int choice = sc.nextInt();

		switch (choice) {

		case 1:
			System.out.printf("Available Balance: Rs. %.2f%n", balance);
			break;

		case 2:
			System.out.print("Enter Amount to Add: ");
			double add = sc.nextDouble();
			balance += add;
			System.out.printf("Updated Balance: Rs. %.2f%n", balance);
			break;

		case 3:
			System.out.print("Enter Amount to Send: ");
			double send = sc.nextDouble();

			if (send <= balance) {
				balance -= send;
				System.out.printf("Transaction Successful!%n");
				System.out.printf("Remaining Balance: Rs. %.2f%n", balance);
			} else {
				System.out.println("Insufficient Balance!");
			}
			break;

		default:
			System.out.println("Invalid Choice!");
		}

		sc.close();
	}
}