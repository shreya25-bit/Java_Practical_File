package practicals;

import java.util.Scanner;

public class College_Admission_Profile {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept student details
		System.out.print("Enter Student Name: ");
		String studentName = sc.nextLine();

		System.out.print("Enter Father's Name: ");
		String fatherName = sc.nextLine();

		System.out.print("Enter Course Name: ");
		String courseName = sc.nextLine();

		System.out.print("Enter Roll Number: ");
		int rollNumber = sc.nextInt();

		System.out.print("Enter Age: ");
		int age = sc.nextInt();

		System.out.print("Enter 12th Percentage: ");
		double percentage = sc.nextDouble();

		// Check admission eligibility
		boolean eligible = percentage >= 60;

		// Display student profile
		System.out.println("\n====================================");
		System.out.println("      COLLEGE ADMISSION PROFILE");
		System.out.println("====================================");
		System.out.println("Student Name     : " + studentName);
		System.out.println("Father's Name    : " + fatherName);
		System.out.println("Course           : " + courseName);
		System.out.println("Roll Number      : " + rollNumber);
		System.out.println("Age              : " + age);
		System.out.printf("12th Percentage  : %.2f%%\n", percentage);

		if (eligible) {
			System.out.println("Admission Status : ELIGIBLE");
		} else {
			System.out.println("Admission Status : NOT ELIGIBLE");
		}

		System.out.println("====================================");

		// Close Scanner object
		sc.close();
	}
}