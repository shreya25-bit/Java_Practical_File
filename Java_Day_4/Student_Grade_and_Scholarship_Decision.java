package practicals;

import java.util.Scanner;

public class Student_Grade_and_Scholarship_Decision {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept student details
		System.out.print("Enter Student Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Percentage: ");
		double percentage = sc.nextDouble();

		char grade;

		// Determine grade
		if (percentage >= 90)
			grade = 'A';
		else if (percentage >= 80)
			grade = 'B';
		else if (percentage >= 70)
			grade = 'C';
		else if (percentage >= 60)
			grade = 'D';
		else
			grade = 'F';

		// Scholarship decision
		boolean scholarship = percentage >= 85;

		// Display result
		System.out.println("\n===== STUDENT RESULT =====");
		System.out.println("Student Name : " + name);
		System.out.printf("Percentage   : %.2f%%%n", percentage);
		System.out.println("Grade        : " + grade);

		if (scholarship)
			System.out.println("Scholarship  : ELIGIBLE");
		else
			System.out.println("Scholarship  : NOT ELIGIBLE");

		sc.close();
	}
}