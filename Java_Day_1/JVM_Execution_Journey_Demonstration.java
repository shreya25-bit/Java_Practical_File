package practicals;

import java.util.Scanner;

public class JVM_Execution_Journey_Demonstration {
	
		public static void main(String[] args) {

			// Create Scanner object
			Scanner sc = new Scanner(System.in);

			// Accept student name
			System.out.print("Enter Student Name: ");
			String studentName = sc.nextLine();

			// Storing JVM execution stages
			String stage1 = "Java Source Code (.java)";
			String stage2 = "Java Compiler (javac)";
			String stage3 = "Bytecode (.class)";
			String stage4 = "Class Loader";
			String stage5 = "JVM Execution Engine";
			String stage6 = "Machine Output";

			// Display the execution journey
			System.out.println("\nJVM EXECUTION JOURNEY");
			System.out.println("Student: " + studentName);
			System.out.println("1. " + stage1);
			System.out.println("2. " + stage2);
			System.out.println("3. " + stage3);
			System.out.println("4. " + stage4);
			System.out.println("5. " + stage5);
			System.out.println("6. " + stage6);

			// Close Scanner
			sc.close();
		}
	}


