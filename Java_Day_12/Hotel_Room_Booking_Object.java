package practicals;

import java.util.Scanner;

// Hotel Room class
class HotelRoom {

	// Instance variables
	int roomNumber;
	String roomType;
	boolean isBooked;

	// Default constructor
	public HotelRoom() {

		roomNumber = 0;
		roomType = "Standard";
		isBooked = false;
	}

	// Parameterized constructor
	public HotelRoom(int roomNumber, String roomType, boolean isBooked) {

		this.roomNumber = roomNumber;
		this.roomType = roomType;
		this.isBooked = isBooked;
	}

	// Method to display room details
	public void displayDetails() {

		System.out.println("\nHOTEL ROOM DETAILS");
		System.out.println("Room Number : " + roomNumber);
		System.out.println("Room Type   : " + roomType);

		if (isBooked)
			System.out.println("Status      : Booked");
		else
			System.out.println("Status      : Available");
	}
}

// Main class
public class Hotel_Room_Booking_Object {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept room details
		System.out.print("Enter Room Number: ");
		int roomNumber = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Room Type: ");
		String roomType = sc.nextLine();

		System.out.print("Is Room Booked? (true/false): ");
		boolean isBooked = sc.nextBoolean();

		// Create object using parameterized constructor
		HotelRoom room = new HotelRoom(roomNumber, roomType, isBooked);

		// Display room details
		room.displayDetails();

		// Close Scanner
		sc.close();
	}
}