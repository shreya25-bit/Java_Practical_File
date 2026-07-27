package practicals;

import java.util.Scanner;

public class Electricity_Consumption_Estimator {

	// Method for room
	public static double calculateBill(int units) {
		return units * 6;
	}

	// Overloaded method for laboratory
	public static double calculateBill(int units, double equipmentCharge) {
		return (units * 6) + equipmentCharge;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Consumer Type (Room/Laboratory): ");
		String consumerType = sc.nextLine();

		System.out.print("Enter Units Consumed: ");
		int units = sc.nextInt();

		double totalBill;

		if (consumerType.equalsIgnoreCase("Room")) {

			totalBill = calculateBill(units);

			System.out.println("\n===== ELECTRICITY BILL =====");
			System.out.println("Consumer Type : Room");
			System.out.printf("Total Bill    : Rs. %.2f%n", totalBill);

		} else {

			System.out.print("Enter Equipment Charge: ");
			double equipmentCharge = sc.nextDouble();

			totalBill = calculateBill(units, equipmentCharge);

			System.out.println("\n===== ELECTRICITY BILL =====");
			System.out.println("Consumer Type    : Laboratory");
			System.out.printf("Energy Charge    : Rs. %.2f%n", units * 6.0);
			System.out.printf("Equipment Charge : Rs. %.2f%n", equipmentCharge);
			System.out.printf("Total Bill       : Rs. %.2f%n", totalBill);
		}

		sc.close();
	}
}