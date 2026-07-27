package practicals;

import java.util.Scanner;

public class Employee_Salary_Slip {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept employee details
		System.out.print("Enter Employee Name: ");
		String employeeName = sc.nextLine();

		System.out.print("Enter Basic Salary: ");
		double basicSalary = sc.nextDouble();

		// Calculate allowances and deduction
		double hra = (basicSalary * 20) / 100;
		double da = (basicSalary * 10) / 100;
		double pf = (basicSalary * 12) / 100;

		// Calculate gross and net salary
		double grossSalary = basicSalary + hra + da;
		double netSalary = grossSalary - pf;

		// Display salary slip
		System.out.println("\n==============================");
		System.out.println("        SALARY SLIP");
		System.out.println("==============================");
		System.out.println("Employee Name : " + employeeName);
		System.out.printf("Basic Salary  : Rs. %.2f%n", basicSalary);
		System.out.printf("HRA (20%%)     : Rs. %.2f%n", hra);
		System.out.printf("DA (10%%)      : Rs. %.2f%n", da);
		System.out.printf("PF (12%%)      : Rs. %.2f%n", pf);
		System.out.println("------------------------------");
		System.out.printf("Gross Salary  : Rs. %.2f%n", grossSalary);
		System.out.printf("Net Salary    : Rs. %.2f%n", netSalary);
		System.out.println("==============================");

		// Close Scanner
		sc.close();
	}
}