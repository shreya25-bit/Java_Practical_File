package practicals;

import java.util.Scanner;

// Course class
class Course {

	// Instance variables
	String courseCode;
	String courseName;
	int duration;

	// Default constructor
	public Course() {

		courseCode = "NA";
		courseName = "Not Assigned";
		duration = 0;
	}

	// Parameterized constructor
	public Course(String courseCode, String courseName, int duration) {

		this.courseCode = courseCode;
		this.courseName = courseName;
		this.duration = duration;
	}

	// Method to display course details
	public void displayDetails() {

		System.out.println("\nCOURSE ENROLLMENT RECORD");
		System.out.println("Course Code : " + courseCode);
		System.out.println("Course Name : " + courseName);
		System.out.println("Duration    : " + duration + " Weeks");
	}
}

// Main class
public class Course_Enrollment_Record {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept course details
		System.out.print("Enter Course Code: ");
		String code = sc.nextLine();

		System.out.print("Enter Course Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Course Duration (Weeks): ");
		int duration = sc.nextInt();

		// Create object using parameterized constructor
		Course course = new Course(code, name, duration);

		// Display course details
		course.displayDetails();

		// Close Scanner
		sc.close();
	}
}