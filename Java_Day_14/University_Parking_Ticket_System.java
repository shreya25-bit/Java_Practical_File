package practicals;

import java.util.Scanner;

// Parking Ticket class
class ParkingTicket {

	// Instance variables
	String vehicleNumber;
	String vehicleType;
	int parkingHours;
	double parkingFee;

	// Parameterized constructor
	public ParkingTicket(String vehicleNumber, String vehicleType, int parkingHours) {

		this.vehicleNumber = vehicleNumber;
		this.vehicleType = vehicleType;
		this.parkingHours = parkingHours;

		// Calculate parking fee
		if (vehicleType.equalsIgnoreCase("Bike")) {
			parkingFee = parkingHours * 10;
		} else if (vehicleType.equalsIgnoreCase("Car")) {
			parkingFee = parkingHours * 20;
		} else if (vehicleType.equalsIgnoreCase("Bus")) {
			parkingFee = parkingHours * 50;
		} else {
			parkingFee = 0;
		}
	}

	// Method to display ticket
	public void displayTicket() {

		System.out.println("\n===== UNIVERSITY PARKING TICKET =====");
		System.out.println("Vehicle Number : " + vehicleNumber);
		System.out.println("Vehicle Type   : " + vehicleType);
		System.out.println("Parking Hours  : " + parkingHours);
		System.out.printf("Parking Fee    : Rs. %.2f%n", parkingFee);
	}
}

// Main class
public class University_Parking_Ticket_System {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept vehicle details
		System.out.print("Enter Vehicle Number: ");
		String vehicleNumber = sc.nextLine();

		System.out.print("Enter Vehicle Type (Bike/Car/Bus): ");
		String vehicleType = sc.nextLine();

		System.out.print("Enter Parking Hours: ");
		int parkingHours = sc.nextInt();

		// Create object
		ParkingTicket ticket = new ParkingTicket(vehicleNumber, vehicleType, parkingHours);

		// Display ticket
		ticket.displayTicket();

		// Close Scanner
		sc.close();
	}
}