package practicals;

import java.util.Scanner;

public class Class_Attendance_Analysis {

	// Method to read attendance values
	public static void readAttendance(double[] values, Scanner sc) {

		System.out.println("Enter Attendance of Students:");

		for (int i = 0; i < values.length; i++) {

			while (true) {

				values[i] = sc.nextDouble();

				if (values[i] >= 0 && values[i] <= 100) {
					break;
				}

				System.out.print("Invalid! Enter attendance between 0 and 100: ");
			}
		}
	}

	// Method to calculate average attendance
	public static double calculateAverage(double[] values) {

		double sum = 0;

		for (int i = 0; i < values.length; i++) {
			sum += values[i];
		}

		return sum / values.length;
	}

	// Method to count students below attendance limit
	public static int countShortage(double[] values, double limit) {

		int count = 0;

		for (int i = 0; i < values.length; i++) {

			if (values[i] < limit) {
				count++;
			}
		}

		return count;
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Read number of students
		System.out.print("Enter Number of Students: ");
		int numberOfStudents = sc.nextInt();

		// Create attendance array
		double[] attendance = new double[numberOfStudents];

		// Call methods
		readAttendance(attendance, sc);

		double average = calculateAverage(attendance);

		int shortage = countShortage(attendance, 75);

		// Display final result
		System.out.println("\nCLASS ATTENDANCE");
		System.out.printf("Class Average: %.2f%%\n", average);
		System.out.println("Students Below 75%: " + shortage);

		// Close Scanner
		sc.close();
	}
}