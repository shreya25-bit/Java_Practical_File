package practicals;

import java.util.Scanner;

public class Monthly_Sales_Performance {

	// Method to read monthly sales
	public static void readSales(double[] sales, Scanner sc) {

		System.out.println("Enter Sales for 6 Months:");

		for (int i = 0; i < sales.length; i++) {

			while (true) {

				sales[i] = sc.nextDouble();

				if (sales[i] >= 0) {
					break;
				}

				System.out.print("Invalid! Enter a positive sales amount: ");
			}
		}
	}

	// Method to calculate total sales
	public static double calculateTotal(double[] sales) {

		double total = 0;

		for (int i = 0; i < sales.length; i++) {
			total += sales[i];
		}

		return total;
	}

	// Method to find highest sales
	public static double findHighest(double[] sales) {

		double highest = sales[0];

		for (int i = 1; i < sales.length; i++) {

			if (sales[i] > highest) {
				highest = sales[i];
			}
		}

		return highest;
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Create sales array
		double[] sales = new double[6];

		// Call methods
		readSales(sales, sc);

		double total = calculateTotal(sales);

		double highest = findHighest(sales);

		// Display result
		System.out.println("\nMONTHLY SALES REPORT");
		System.out.printf("Total Sales: Rs. %.2f%n", total);
		System.out.printf("Highest Sales: Rs. %.2f%n", highest);

		// Close Scanner
		sc.close();
	}
}