package practicals;

import java.util.Scanner;

// Class to store student details
class Student {

	// Instance variables
	String name;
	String rollNumber;
	String course;
	double cgpa;

	// Method to accept details
	public void inputDetails(Scanner sc) {

		System.out.print("Enter Student Name: ");
		name = sc.nextLine();

		System.out.print("Enter Roll Number: ");
		rollNumber = sc.nextLine();

		System.out.print("Enter Course: ");
		course = sc.nextLine();

		System.out.print("Enter CGPA: ");
		cgpa = sc.nextDouble();
	}

	// Method to display details
	public void displayProfile() {

		System.out.println("\nSTUDENT ACADEMIC PROFILE");
		System.out.println("Student Name : " + name);
		System.out.println("Roll Number  : " + rollNumber);
		System.out.println("Course       : " + course);
		System.out.printf("CGPA         : %.2f%n", cgpa);
	}
}

// Main class
public class Student_Academic_Profile {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Create Student object
		Student student = new Student();

		// Call methods
		student.inputDetails(sc);
		student.displayProfile();

		// Close Scanner
		sc.close();
	}
}