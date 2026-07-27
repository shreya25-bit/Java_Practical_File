package practicals;

import java.util.Scanner;

public class Internal_Assessment_Summary {

	// Method to read marks
	public static void readMarks(int[] marks, Scanner sc) {

		System.out.println("Enter Internal Assessment Marks:");

		for (int i = 0; i < marks.length; i++) {

			while (true) {

				System.out.print("Student " + (i + 1) + ": ");
				marks[i] = sc.nextInt();

				if (marks[i] >= 0 && marks[i] <= 100)
					break;

				System.out.println("Invalid! Marks should be between 0 and 100.");
			}
		}
	}

	// Method to calculate average
	public static double calculateAverage(int[] marks) {

		int total = 0;

		for (int i = 0; i < marks.length; i++) {
			total += marks[i];
		}

		return (double) total / marks.length;
	}

	// Method to count passed students
	public static int countPass(int[] marks) {

		int pass = 0;

		for (int i = 0; i < marks.length; i++) {

			if (marks[i] >= 40)
				pass++;
		}

		return pass;
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Read number of students
		System.out.print("Enter Number of Students: ");
		int numberOfStudents = sc.nextInt();

		// Create array
		int[] marks = new int[numberOfStudents];

		// Read marks
		readMarks(marks, sc);

		// Calculate results
		double average = calculateAverage(marks);
		int passedStudents = countPass(marks);

		// Display report
		System.out.println("\nINTERNAL ASSESSMENT SUMMARY");
		System.out.printf("Class Average : %.2f%n", average);
		System.out.println("Passed Students : " + passedStudents);
		System.out.println("Failed Students : " + (numberOfStudents - passedStudents));

		// Close Scanner
		sc.close();
	}
}