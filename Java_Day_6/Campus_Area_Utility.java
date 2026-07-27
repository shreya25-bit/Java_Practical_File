package practicals;

import java.util.Scanner;

public class Campus_Area_Utility {

	// Area of rectangle
	public static double calculateArea(double length, double breadth) {
		return length * breadth;
	}

	// Area of circle
	public static double calculateArea(double radius) {
		return 3.14 * radius * radius;
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("===== AREA CALCULATOR =====");
		System.out.println("1. Rectangle");
		System.out.println("2. Circle");
		System.out.print("Enter Choice: ");

		int choice = sc.nextInt();

		switch (choice) {

		case 1:

			System.out.print("Enter Length: ");
			double length = sc.nextDouble();

			System.out.print("Enter Breadth: ");
			double breadth = sc.nextDouble();

			System.out.printf("Area = %.2f%n", calculateArea(length, breadth));
			break;

		case 2:

			System.out.print("Enter Radius: ");
			double radius = sc.nextDouble();

			System.out.printf("Area = %.2f%n", calculateArea(radius));
			break;

		default:

			System.out.println("Invalid Choice!");
		}

		sc.close();
	}
}