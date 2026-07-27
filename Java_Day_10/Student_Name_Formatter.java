package practicals;

import java.util.Scanner;

public class Student_Name_Formatter {

	// Method to format the student's name
	public static void formatName(String name) {

		// Remove extra spaces
		name = name.trim();

		// Convert to uppercase
		String upperCaseName = name.toUpperCase();

		// Convert to lowercase
		String lowerCaseName = name.toLowerCase();

		// First character
		char firstCharacter = name.charAt(0);

		// Display formatted information
		System.out.println("\nSTUDENT NAME FORMATTER");
		System.out.println("Original Name      : " + name);
		System.out.println("Uppercase Name     : " + upperCaseName);
		System.out.println("Lowercase Name     : " + lowerCaseName);
		System.out.println("Total Characters   : " + name.length());
		System.out.println("First Character    : " + firstCharacter);
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept student name
		System.out.print("Enter Student Name: ");
		String studentName = sc.nextLine();

		// Call method
		formatName(studentName);

		// Close Scanner
		sc.close();
	}
}