package practicals;

import java.util.Scanner;

public class Training_Feedback_Text_Analyzer {

	// Method to count words
	public static int countWords(String feedback) {

		String[] words = feedback.trim().split("\\s+");
		return words.length;
	}

	// Method to count vowels
	public static int countVowels(String feedback) {

		int vowels = 0;

		feedback = feedback.toLowerCase();

		for (int i = 0; i < feedback.length(); i++) {

			char ch = feedback.charAt(i);

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				vowels++;
			}
		}

		return vowels;
	}

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Accept feedback
		System.out.print("Enter Training Feedback: ");
		String feedback = sc.nextLine();

		// Calculate results
		int characters = feedback.length();
		int words = countWords(feedback);
		int vowels = countVowels(feedback);

		// Display report
		System.out.println("\nTRAINING FEEDBACK REPORT");
		System.out.println("Characters : " + characters);
		System.out.println("Words      : " + words);
		System.out.println("Vowels     : " + vowels);

		// Close Scanner
		sc.close();
	}
}