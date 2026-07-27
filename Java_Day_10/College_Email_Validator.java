package practicals;

import java.util.Scanner;

public class College_Email_Validator {

	// Method to validate college email
	public static boolean isValidEmail(String email) {

		if (email.endsWith("@chitkara.edu.in")) {
			return true;
		} else {
			return false;
		}
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Read email address
		System.out.print("Enter College Email Address: ");
		String email = sc.nextLine();

		// Validate email
		if (isValidEmail(email)) {

			System.out.println("\nCOLLEGE EMAIL VALIDATOR");
			System.out.println("Status : Valid College Email");

		} else {

			System.out.println("\nCOLLEGE EMAIL VALIDATOR");
			System.out.println("Status : Invalid College Email");
		}

		// Close Scanner
		sc.close();
	}
}