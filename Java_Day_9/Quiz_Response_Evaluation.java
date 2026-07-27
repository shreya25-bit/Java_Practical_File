package practicals;

import java.util.Scanner;

public class Quiz_Response_Evaluation {

	// Method to read correct answers
	public static void readCorrectAnswers(char[] correctAnswers, Scanner sc) {

		System.out.println("Enter Correct Answers:");

		for (int i = 0; i < correctAnswers.length; i++) {

			while (true) {

				System.out.print("Question " + (i + 1) + ": ");
				correctAnswers[i] = Character.toUpperCase(sc.next().charAt(0));

				if (correctAnswers[i] >= 'A' && correctAnswers[i] <= 'D')
					break;

				System.out.println("Invalid! Enter only A, B, C or D.");
			}
		}
	}

	// Method to read student responses
	public static void readStudentAnswers(char[] studentAnswers, Scanner sc) {

		System.out.println("\nEnter Student Answers:");

		for (int i = 0; i < studentAnswers.length; i++) {

			while (true) {

				System.out.print("Question " + (i + 1) + ": ");
				studentAnswers[i] = Character.toUpperCase(sc.next().charAt(0));

				if (studentAnswers[i] >= 'A' && studentAnswers[i] <= 'D')
					break;

				System.out.println("Invalid! Enter only A, B, C or D.");
			}
		}
	}

	// Method to count correct answers
	public static int countCorrectAnswers(char[] correctAnswers, char[] studentAnswers) {

		int correct = 0;

		for (int i = 0; i < correctAnswers.length; i++) {

			if (correctAnswers[i] == studentAnswers[i]) {
				correct++;
			}
		}

		return correct;
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Read number of questions
		System.out.print("Enter Number of Questions: ");
		int numberOfQuestions = sc.nextInt();

		// Create arrays
		char[] correctAnswers = new char[numberOfQuestions];
		char[] studentAnswers = new char[numberOfQuestions];

		// Read inputs
		readCorrectAnswers(correctAnswers, sc);
		readStudentAnswers(studentAnswers, sc);

		// Calculate score
		int correct = countCorrectAnswers(correctAnswers, studentAnswers);
		int incorrect = numberOfQuestions - correct;

		// Display report
		System.out.println("\nQUIZ RESPONSE EVALUATION");
		System.out.println("Correct Answers   : " + correct);
		System.out.println("Incorrect Answers : " + incorrect);
		System.out.printf("Score             : %.2f%%%n",
				(correct * 100.0) / numberOfQuestions);

		// Close Scanner
		sc.close();
	}
}