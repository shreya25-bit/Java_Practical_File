package practicals;

import java.util.Scanner;

public class Tax_Adjusted_Sales_Array {

	// Method to read sales values
	public static void readSales(double[] sales, Scanner sc) {

		System.out.println("Enter Sales Amounts:");

		for (int i = 0; i < sales.length; i++) {

			while (true) {

				sales[i] = sc.nextDouble();

				if (sales[i] >= 0) {
					break;
				}

				System.out.print("Invalid! Enter a positive value: ");
			}
		}
	}

	// Method to return tax-adjusted array
	public static double[] calculateTaxAdjustedSales(double[] sales, double taxRate) {

		double[] adjustedSales = new double[sales.length];

		for (int i = 0; i < sales.length; i++) {

			adjustedSales[i] = sales[i] + (sales[i] * taxRate / 100);

		}

		return adjustedSales;
	}

	// Method to display adjusted sales
	public static void displaySales(double[] adjustedSales) {

		System.out.println("\nTAX ADJUSTED SALES");

		for (int i = 0; i < adjustedSales.length; i++) {

			System.out.printf("Month %d : Rs. %.2f%n", (i + 1), adjustedSales[i]);

		}
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Read number of months
		System.out.print("Enter Number of Months: ");
		int numberOfMonths = sc.nextInt();

		// Create sales array
		double[] sales = new double[numberOfMonths];

		// Read sales
		readSales(sales, sc);

		// Read tax percentage
		System.out.print("Enter Tax Percentage: ");
		double taxRate = sc.nextDouble();

		// Calculate adjusted sales
		double[] adjustedSales = calculateTaxAdjustedSales(sales, taxRate);

		// Display result
		displaySales(adjustedSales);

		// Close Scanner
		sc.close();
	}
}