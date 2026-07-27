package practicals;

import java.util.Scanner;

public class Training_Feedback_Summary {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept trainee details
		System.out.print("Enter Trainee Name: ");
		String traineeName = sc.nextLine();

		System.out.print("Enter Training Program Name: ");
		String trainingName = sc.nextLine();

		System.out.print("Enter Trainer Name: ");
		String trainerName = sc.nextLine();

		System.out.print("Enter Feedback Rating (1-5): ");
		int rating = sc.nextInt();

		sc.nextLine(); // Consume newline

		System.out.print("Enter Feedback Comments: ");
		String comments = sc.nextLine();

		// Display feedback summary
		System.out.println("\n====================================");
		System.out.println("      TRAINING FEEDBACK SUMMARY");
		System.out.println("====================================");
		System.out.println("Trainee Name    : " + traineeName);
		System.out.println("Training        : " + trainingName);
		System.out.println("Trainer         : " + trainerName);
		System.out.println("Rating          : " + rating + "/5");
		System.out.println("Comments        : " + comments);
		System.out.println("====================================");
		System.out.println("Thank You for Your Feedback!");
		System.out.println("====================================");

		// Close Scanner
		sc.close();
	}
}