package practicals;

import java.util.Scanner;

// Employee class
class Employee {

	// Instance variables
	int employeeId;
	String employeeName;
	double salary;

	// Default constructor
	public Employee() {

		employeeId = 0;
		employeeName = "Not Assigned";
		salary = 0.0;
	}

	// Parameterized constructor
	public Employee(int id, String name, double sal) {

		employeeId = id;
		employeeName = name;
		salary = sal;
	}

	// Method to display employee details
	public void displayDetails() {

		System.out.println("\nEMPLOYEE DETAILS");
		System.out.println("Employee ID   : " + employeeId);
		System.out.println("Employee Name : " + employeeName);
		System.out.printf("Salary        : Rs. %.2f%n", salary);
	}
}

// Main class
public class Employee_Record_With_Constructor_Overloading {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept employee details
		System.out.print("Enter Employee ID: ");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Employee Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Salary: ");
		double salary = sc.nextDouble();

		// Create object using parameterized constructor
		Employee emp = new Employee(id, name, salary);

		// Display details
		emp.displayDetails();

		// Close Scanner
		sc.close();
	}
}