package practicals;

import java.util.Scanner;

public class University_Parking_Fee_Calculator {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept vehicle details
		System.out.print("Enter Vehicle Number: ");
		String vehicleNumber = sc.nextLine();

		System.out.print("Enter Vehicle Type (1-Two Wheeler, 2-Car): ");
		int vehicleType = sc.nextInt();

		System.out.print("Enter Parking Hours: ");
		int hours = sc.nextInt();

		double fee = 0;

		// Calculate parking fee
		if (vehicleType == 1) {
			fee = hours * 10;
		} else if (vehicleType == 2) {
			fee = hours * 20;
		} else {
			System.out.println("Invalid Vehicle Type!");
			sc.close();
			return;
		}

		// Display receipt
		System.out.println("\n===== PARKING RECEIPT =====");
		System.out.println("Vehicle Number : " + vehicleNumber);
		System.out.println("Parking Hours  : " + hours);
		System.out.printf("Parking Fee    : Rs. %.2f%n", fee);

		sc.close();
	}
}