package practicals;

import java.util.Scanner;

public class Five_Subject_Marks_Dashboard {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		int[] marks = new int[5];

		int total = 0;
		int passed = 0;
		int failed = 0;

		// Read marks
		for (int i = 0; i < marks.length; i++) {

			while (true) {

				System.out.print("Enter Marks of Subject " + (i + 1) + ": ");
				marks[i] = sc.nextInt();

				if (marks[i] >= 0 && marks[i] <= 100)
					break;

				System.out.println("Marks should be between 0 and 100.");
			}

			total += marks[i];

			if (marks[i] >= 40)
				passed++;
			else
				failed++;
		}

		double average = total / 5.0;

		// Display dashboard
		System.out.println("\n===== MARKS DASHBOARD =====");

		for (int i = 0; i < marks.length; i++) {

			System.out.println("Subject " + (i + 1) + " : " + marks[i]);

		}

		System.out.println("Total Marks      : " + total);
		System.out.printf("Average Marks    : %.2f\n", average);
		System.out.println("Passed Subjects  : " + passed);
		System.out.println("Failed Subjects  : " + failed);

		sc.close();
	}
}