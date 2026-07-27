package practicals;

import java.util.Scanner;

// Product class
class Product {

	// Instance variables
	int productId;
	String productName;
	double price;
	int quantity;

	// Parameterized constructor using this keyword
	public Product(int productId, String productName, double price, int quantity) {

		this.productId = productId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}

	// Method to calculate total bill
	public double calculateBill() {

		return this.price * this.quantity;
	}

	// Method to display bill
	public void displayBill() {

		System.out.println("\nPRODUCT BILL");
		System.out.println("Product ID   : " + this.productId);
		System.out.println("Product Name : " + this.productName);
		System.out.printf("Price        : Rs. %.2f%n", this.price);
		System.out.println("Quantity     : " + this.quantity);
		System.out.printf("Total Bill   : Rs. %.2f%n", calculateBill());
	}
}

// Main class
public class Product_Billing_With_This {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept product details
		System.out.print("Enter Product ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Product Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Product Price: ");
		double price = sc.nextDouble();

		System.out.print("Enter Quantity: ");
		int quantity = sc.nextInt();

		// Create object
		Product product = new Product(id, name, price, quantity);

		// Display bill
		product.displayBill();

		// Close Scanner
		sc.close();
	}
}