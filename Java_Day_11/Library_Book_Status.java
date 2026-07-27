package practicals;

import java.util.Scanner;

// Class to store book details
class LibraryBook {

	// Instance variables
	String bookTitle;
	String authorName;
	boolean isIssued;

	// Method to accept book details
	public void inputDetails(Scanner sc) {

		System.out.print("Enter Book Title: ");
		bookTitle = sc.nextLine();

		System.out.print("Enter Author Name: ");
		authorName = sc.nextLine();

		System.out.print("Is the Book Issued? (true/false): ");
		isIssued = sc.nextBoolean();
	}

	// Method to display book status
	public void displayStatus() {

		System.out.println("\nLIBRARY BOOK STATUS");
		System.out.println("Book Title  : " + bookTitle);
		System.out.println("Author Name : " + authorName);

		if (isIssued) {
			System.out.println("Status      : Issued");
		} else {
			System.out.println("Status      : Available");
		}
	}
}

// Main class
public class Library_Book_Status {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		// Create LibraryBook object
		LibraryBook book = new LibraryBook();

		// Accept and display details
		book.inputDetails(sc);
		book.displayStatus();

		// Close Scanner
		sc.close();
	}
}