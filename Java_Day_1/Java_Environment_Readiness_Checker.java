package practicals;

import java.util.Scanner;

public class Java_Environment_Readiness_Checker {

	public static void main(String[] args) {
		
		// Step 1:  we will first create scanner object to accept input
		Scanner sc = new Scanner(System.in);
		
		// Step 2: Accept student name and lab name from the user!
		 System.out.print("Enter Student Name: ");
	        String studentName = sc.nextLine();
	        
	     System.out.print("Enter Laboratory Name: ");
	        String labName = sc.nextLine();
	        
	   // Step 3: Display readiness message
	        System.out.println("\nJAVA LAB READINESS CHECK");
	        System.out.println("Student Name: " + studentName);
	        System.out.println("Laboratory: " + labName);
	        System.out.println("Status: Java environment is ready.");
	        System.out.println("Compile: javac LabReadinessChecker.java");
	        System.out.println("Run: java LabReadinessChecker");
	  
	   // Step 4: Close  the Scanner
	        sc.close();
	    }

}
