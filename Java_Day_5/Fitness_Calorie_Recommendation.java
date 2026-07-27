package practicals;

import java.util.Scanner;

public class Fitness_Calorie_Recommendation {

	// Method to calculate calories
	public static double calculateCalories(double weight) {

		return weight * 30;
	}

	// Method to display recommendation
	public static void displayRecommendation(String name, double calories) {

		System.out.println("\n===== FITNESS REPORT =====");
		System.out.println("Name                : " + name);
		System.out.printf("Recommended Calories: %.2f kcal%n", calories);

		if (calories < 1800)
			System.out.println("Recommendation      : Light Diet");

		else if (calories <= 2500)
			System.out.println("Recommendation      : Balanced Diet");

		else
			System.out.println("Recommendation      : High Energy Diet");
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Weight (kg): ");
		double weight = sc.nextDouble();

		double calories = calculateCalories(weight);

		displayRecommendation(name, calories);

		sc.close();
	}
}