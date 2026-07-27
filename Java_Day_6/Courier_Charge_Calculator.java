package practicals;

import java.util.Scanner;

public class Courier_Charge_Calculator {

	// Method for local courier
	public static double calculateCharge(double weight) {
		return weight * 50;
	}

	// Overloaded method for national courier
	public static double calculateCharge(double weight, double extraCharge) {
		return (weight * 50) + extraCharge;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Courier Type (Local/National): ");
		String type = sc.nextLine();

		System.out.print("Enter Weight (kg): ");
		double weight = sc.nextDouble();

		double totalCharge;

		if (type.equalsIgnoreCase("Local")) {

			totalCharge = calculateCharge(weight);

		} else {

			System.out.print("Enter Extra Charge: ");
			double extraCharge = sc.nextDouble();

			totalCharge = calculateCharge(weight, extraCharge);
		}

		System.out.println("\n===== COURIER BILL =====");
		System.out.println("Courier Type : " + type);
		System.out.printf("Total Charge : Rs. %.2f%n", totalCharge);

		sc.close();
	}
}