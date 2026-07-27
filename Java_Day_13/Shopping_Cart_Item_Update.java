package practicals;

import java.util.Scanner;

// Shopping Cart class
class ShoppingCart {

	// Instance variables
	int itemId;
	String itemName;
	double price;
	int quantity;

	// Parameterized constructor
	public ShoppingCart(int itemId, String itemName, double price, int quantity) {

		this.itemId = itemId;
		this.itemName = itemName;
		this.price = price;
		this.quantity = quantity;
	}

	// Method to update quantity
	public void updateQuantity(int quantity) {

		this.quantity = quantity;
	}

	// Method to calculate total price
	public double calculateTotal() {

		return this.price * this.quantity;
	}

	// Method to display cart details
	public void displayCart() {

		System.out.println("\nSHOPPING CART DETAILS");
		System.out.println("Item ID      : " + this.itemId);
		System.out.println("Item Name    : " + this.itemName);
		System.out.printf("Price        : Rs. %.2f%n", this.price);
		System.out.println("Quantity     : " + this.quantity);
		System.out.printf("Total Amount : Rs. %.2f%n", calculateTotal());
	}
}

// Main class
public class Shopping_Cart_Item_Update {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept item details
		System.out.print("Enter Item ID: ");
		int itemId = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Item Name: ");
		String itemName = sc.nextLine();

		System.out.print("Enter Item Price: ");
		double price = sc.nextDouble();

		System.out.print("Enter Initial Quantity: ");
		int quantity = sc.nextInt();

		// Create ShoppingCart object
		ShoppingCart cart = new ShoppingCart(itemId, itemName, price, quantity);

		// Update quantity
		System.out.print("Enter Updated Quantity: ");
		int updatedQuantity = sc.nextInt();

		cart.updateQuantity(updatedQuantity);

		// Display updated cart
		cart.displayCart();

		// Close Scanner
		sc.close();
	}
}