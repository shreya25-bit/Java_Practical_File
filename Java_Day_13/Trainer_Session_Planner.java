package practicals;

import java.util.Scanner;

// Trainer class
class Trainer {

	// Instance variables
	String trainerName;
	String sessionName;
	int duration;

	// Default constructor
	public Trainer() {

		this("Not Assigned", "Java Basics", 2);
	}

	// Parameterized constructor
	public Trainer(String trainerName, String sessionName, int duration) {

		this.trainerName = trainerName;
		this.sessionName = sessionName;
		this.duration = duration;
	}

	// Method to display details
	public void displayDetails() {

		System.out.println("\nTRAINER SESSION DETAILS");
		System.out.println("Trainer Name : " + trainerName);
		System.out.println("Session Name : " + sessionName);
		System.out.println("Duration     : " + duration + " Hours");
	}
}

// Main class
public class Trainer_Session_Planner {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept trainer details
		System.out.print("Enter Trainer Name: ");
		String trainerName = sc.nextLine();

		System.out.print("Enter Session Name: ");
		String sessionName = sc.nextLine();

		System.out.print("Enter Session Duration (Hours): ");
		int duration = sc.nextInt();

		// Create object using parameterized constructor
		Trainer trainer = new Trainer(trainerName, sessionName, duration);

		// Display details
		trainer.displayDetails();

		// Close Scanner
		sc.close();
	}
}