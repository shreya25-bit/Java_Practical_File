package practicals;

import java.util.Scanner;

// Training Centre class
class TrainingCentre {

	// Instance variables
	String traineeName;
	String courseName;
	double courseFee;
	double attendance;

	// Parameterized constructor
	public TrainingCentre(String traineeName, String courseName, double courseFee, double attendance) {

		this.traineeName = traineeName;
		this.courseName = courseName;
		this.courseFee = courseFee;
		this.attendance = attendance;
	}

	// Method to display trainee details
	public void displayDetails() {

		System.out.println("\n===== TRAINING CENTRE REPORT =====");
		System.out.println("Trainee Name : " + traineeName);
		System.out.println("Course Name  : " + courseName);
		System.out.printf("Course Fee   : Rs. %.2f%n", courseFee);
		System.out.println("Attendance   : " + attendance + "%");

		if (attendance >= 75) {
			System.out.println("Status       : Eligible for Certificate");
		} else {
			System.out.println("Status       : Not Eligible for Certificate");
		}
	}
}

// Main class
public class Training_Centre_Fee_and_Attendance_System {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept trainee details
		System.out.print("Enter Trainee Name: ");
		String traineeName = sc.nextLine();

		System.out.print("Enter Course Name: ");
		String courseName = sc.nextLine();

		System.out.print("Enter Course Fee: ");
		double courseFee = sc.nextDouble();

		System.out.print("Enter Attendance Percentage: ");
		double attendance = sc.nextDouble();

		// Create object
		TrainingCentre trainee = new TrainingCentre(traineeName, courseName, courseFee, attendance);

		// Display report
		trainee.displayDetails();

		// Close Scanner
		sc.close();
	}
}