package practicals;

import java.util.Scanner;

public class Online_Order_Bill_Calculator {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept order details
		System.out.print("Enter Item Name: ");
		String itemName = sc.nextLine();

		System.out.print("Enter Item Price: ");
		double itemPrice = sc.nextDouble();

		System.out.print("Enter Quantity: ");
		int quantity = sc.nextInt();

		System.out.print("Enter Delivery Charge: ");
		double deliveryCharge = sc.nextDouble();

		System.out.print("Enter Discount Percentage: ");
		double discountPercentage = sc.nextDouble();

		// Calculate subtotal
		double subTotal = itemPrice * quantity;

		// Calculate discount amount
		double discountAmount = (subTotal * discountPercentage) / 100;

		// Calculate amount after discount
		double amountAfterDiscount = subTotal - discountAmount;

		// Calculate final payable amount
		double finalAmount = amountAfterDiscount + deliveryCharge;

		// Display bill
		System.out.println("\n==============================");
		System.out.println("         ORDER BILL");
		System.out.println("==============================");
		System.out.println("Item Name          : " + itemName);
		System.out.printf("Item Price         : Rs. %.2f%n", itemPrice);
		System.out.println("Quantity           : " + quantity);
		System.out.printf("Subtotal           : Rs. %.2f%n", subTotal);
		System.out.printf("Discount (%.0f%%)    : Rs. %.2f%n", discountPercentage, discountAmount);
		System.out.printf("Delivery Charge    : Rs. %.2f%n", deliveryCharge);
		System.out.println("------------------------------");
		System.out.printf("Final Payable      : Rs. %.2f%n", finalAmount);
		System.out.println("==============================");

		// Close Scanner
		sc.close();
	}
}