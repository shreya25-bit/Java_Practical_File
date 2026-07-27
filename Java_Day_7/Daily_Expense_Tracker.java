package practicals;

import java.util.Scanner;

public class Daily_Expense_Tracker {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		double[] expenses = new double[7];

		double total = 0;

		// Read daily expenses
		for (int i = 0; i < expenses.length; i++) {

			System.out.print("Enter Expense for Day " + (i + 1) + ": Rs. ");
			expenses[i] = sc.nextDouble();

			total += expenses[i];
		}

		// Read budget limit
		System.out.print("Enter Daily Budget Limit: Rs. ");
		double budget = sc.nextDouble();

		int overBudgetDays = 0;

		for (int i = 0; i < expenses.length; i++) {

			if (expenses[i] > budget)
				overBudgetDays++;
		}

		double average = total / 7;

		// Display report
		System.out.println("\n===== EXPENSE REPORT =====");

		for (int i = 0; i < expenses.length; i++) {

			System.out.printf("Day %d : Rs. %.2f%n", (i + 1), expenses[i]);

		}

		System.out.printf("Total Spending        : Rs. %.2f%n", total);
		System.out.printf("Average Spending      : Rs. %.2f%n", average);
		System.out.println("Days Above Budget     : " + overBudgetDays);

		sc.close();
	}
}