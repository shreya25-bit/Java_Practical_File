package practicals;

import java.util.Scanner;

// Class to represent a bank account
class BankAccount {

	// Instance variables
	String accountHolder;
	int accountNumber;
	double balance;

	// Method to accept account details
	public void inputDetails(Scanner sc) {

		System.out.print("Enter Account Holder Name: ");
		accountHolder = sc.nextLine();

		System.out.print("Enter Account Number: ");
		accountNumber = sc.nextInt();

		System.out.print("Enter Initial Balance: ");
		balance = sc.nextDouble();
	}

	// Method to deposit money
	public void deposit(double amount) {

		balance = balance + amount;
		System.out.println("Amount Deposited Successfully.");
	}

	// Method to withdraw money
	public void withdraw(double amount) {

		if (amount <= balance) {

			balance = balance - amount;
			System.out.println("Amount Withdrawn Successfully.");

		} else {

			System.out.println("Insufficient Balance.");
		}
	}

	// Method to display account details
	public void displayAccount() {

		System.out.println("\nBANK ACCOUNT DETAILS");
		System.out.println("Account Holder : " + accountHolder);
		System.out.println("Account Number : " + accountNumber);
		System.out.printf("Available Balance : Rs. %.2f%n", balance);
	}
}

// Main class
public class Bank_Account_Operations {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Create BankAccount object
		BankAccount account = new BankAccount();

		// Accept details
		account.inputDetails(sc);

		// Display menu
		System.out.println("\n1. Deposit");
		System.out.println("2. Withdraw");
		System.out.print("Enter Your Choice: ");
		int choice = sc.nextInt();

		switch (choice) {

		case 1:

			System.out.print("Enter Deposit Amount: ");
			double depositAmount = sc.nextDouble();

			account.deposit(depositAmount);
			break;

		case 2:

			System.out.print("Enter Withdrawal Amount: ");
			double withdrawAmount = sc.nextDouble();

			account.withdraw(withdrawAmount);
			break;

		default:

			System.out.println("Invalid Choice.");
		}

		// Display updated account details
		account.displayAccount();

		// Close Scanner
		sc.close();
	}
}