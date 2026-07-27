package practicals;

import java.util.Scanner;

// Student class
class Student {

	// Instance variables
	String studentName;
	int rollNumber;
	double marks;
	double attendance;

	// Parameterized constructor
	public Student(String studentName, int rollNumber, double marks, double attendance) {

		this.studentName = studentName;
		this.rollNumber = rollNumber;
		this.marks = marks;
		this.attendance = attendance;
	}

	// Method to display progress
	public void displayProgress() {

		System.out.println("\n===== STUDENT PROGRESS REPORT =====");
		System.out.println("Student Name : " + studentName);
		System.out.println("Roll Number  : " + rollNumber);
		System.out.println("Marks        : " + marks);
		System.out.println("Attendance   : " + attendance + "%");

		if (marks >= 40 && attendance >= 75) {
			System.out.println("Status       : Eligible for Examination");
		} else {
			System.out.println("Status       : Not Eligible for Examination");
		}
	}
}

// Main class
public class College_Student_Progress_Manager {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept student details
		System.out.print("Enter Student Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Roll Number: ");
		int roll = sc.nextInt();

		System.out.print("Enter Marks: ");
		double marks = sc.nextDouble();

		System.out.print("Enter Attendance (%): ");
		double attendance = sc.nextDouble();

		// Create object
		Student student = new Student(name, roll, marks, attendance);

		// Display report
		student.displayProgress();

		// Close Scanner
		sc.close();
	}
}