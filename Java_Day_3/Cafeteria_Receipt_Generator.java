package practicals;

import java.util.Scanner;

public class Cafeteria_Receipt_Generator {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept customer and order details
		System.out.print("Enter Customer Name: ");
		String customerName = sc.nextLine();

		System.out.print("Enter Food Item: ");
		String foodItem = sc.nextLine();

		System.out.print("Enter Price per Item: ");
		double price = sc.nextDouble();

		System.out.print("Enter Quantity: ");
		int quantity = sc.nextInt();

		// Calculate bill
		double subtotal = price * quantity;
		double gst = subtotal * 0.05; // 5% GST
		double totalAmount = subtotal + gst;

		// Display receipt
		System.out.println("\n==================================");
		System.out.println("        CAFETERIA RECEIPT");
		System.out.println("==================================");
		System.out.println("Customer Name : " + customerName);
		System.out.println("Food Item     : " + foodItem);
		System.out.printf("Price         : Rs. %.2f%n", price);
		System.out.println("Quantity      : " + quantity);
		System.out.printf("Subtotal      : Rs. %.2f%n", subtotal);
		System.out.printf("GST (5%%)      : Rs. %.2f%n", gst);
		System.out.println("----------------------------------");
		System.out.printf("Total Bill    : Rs. %.2f%n", totalAmount);
		System.out.println("==================================");
		System.out.println("Thank You! Visit Again.");
		System.out.println("==================================");

		// Close Scanner
		sc.close();
	}
}