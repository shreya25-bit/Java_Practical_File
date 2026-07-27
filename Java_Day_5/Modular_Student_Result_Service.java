package practicals;

import java.util.Scanner;

public class Modular_Student_Result_Service {

	// Method to calculate total marks
	public static int calculateTotal(int m1, int m2, int m3) {
		return m1 + m2 + m3;
	}

	// Method to calculate percentage
	public static double calculatePercentage(int total) {
		return total / 3.0;
	}

	// Method to display result
	public static void displayResult(String name, int total, double percentage) {

		System.out.println("\n===== STUDENT RESULT =====");
		System.out.println("Student Name : " + name);
		System.out.println("Total Marks  : " + total);
		System.out.printf("Percentage   : %.2f%%\n", percentage);

		if (percentage >= 40)
			System.out.println("Result       : PASS");
		else
			System.out.println("Result       : FAIL");
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Student Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Marks of Subject 1: ");
		int m1 = sc.nextInt();

		System.out.print("Enter Marks of Subject 2: ");
		int m2 = sc.nextInt();

		System.out.print("Enter Marks of Subject 3: ");
		int m3 = sc.nextInt();

		int total = calculateTotal(m1, m2, m3);
		double percentage = calculatePercentage(total);

		displayResult(name, total, percentage);

		sc.close();
	}
}