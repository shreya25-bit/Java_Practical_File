package practicals;

import java.util.Scanner;

public class Hostel_Electricity_Matrix {

	// Method to read electricity units
	public static void readUnits(int[][] units, Scanner sc) {

		System.out.println("Enter Electricity Units:");

		for (int i = 0; i < units.length; i++) {

			System.out.println("Hostel Block " + (i + 1));

			for (int j = 0; j < units[i].length; j++) {

				while (true) {

					System.out.print("Room " + (j + 1) + ": ");
					units[i][j] = sc.nextInt();

					if (units[i][j] >= 0)
						break;

					System.out.println("Invalid! Units cannot be negative.");
				}
			}
		}
	}

	// Method to display total units of each block
	public static void displayBlockConsumption(int[][] units) {

		System.out.println("\nHOSTEL ELECTRICITY REPORT");

		for (int i = 0; i < units.length; i++) {

			int total = 0;

			for (int j = 0; j < units[i].length; j++) {
				total += units[i][j];
			}

			System.out.println("Block " + (i + 1) + " Total Units : " + total);
		}
	}

	// Method to calculate overall units
	public static int calculateOverallUnits(int[][] units) {

		int total = 0;

		for (int i = 0; i < units.length; i++) {

			for (int j = 0; j < units[i].length; j++) {

				total += units[i][j];

			}
		}

		return total;
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Read dimensions
		System.out.print("Enter Number of Hostel Blocks: ");
		int blocks = sc.nextInt();

		System.out.print("Enter Number of Rooms in Each Block: ");
		int rooms = sc.nextInt();

		// Create 2D array
		int[][] units = new int[blocks][rooms];

		// Read electricity units
		readUnits(units, sc);

		// Display report
		displayBlockConsumption(units);

		int overallUnits = calculateOverallUnits(units);

		System.out.println("Overall Electricity Units : " + overallUnits);

		// Close Scanner
		sc.close();
	}
}