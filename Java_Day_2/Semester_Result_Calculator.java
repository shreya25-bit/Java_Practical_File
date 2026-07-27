package practicals;

import java.util.Scanner;

public class Semester_Result_Calculator {
	
	public static void main(String[] args) {
		// lets create a Scanner Object
		
		Scanner sc = new Scanner(System.in);
		
		// now take  input of marks of five subjects
		
		System.out.print("Enter marks of Subject 1: ");
		int subject1 = sc.nextInt();
		
		System.out.println("Enter marks of Subject 2:");
		int subject2 = sc.nextInt();
		
		
		System.out.println("Enter marks of Subject 3:");
		int subject3 = sc.nextInt();
		
		
		System.out.println("Enter marks of Subject 4:");
		int subject4 = sc.nextInt();
		
		System.out.println("Enter marks of Subject 5:");
		int subject5 = sc.nextInt();
		
		
		// calculate total and percentage
		
		int total = subject1 + subject2 + subject3 + subject4 + subject5;
		
		double percentage = (double) total / 500 * 100;
		
		// check pass or fail
		boolean isPass = percentage >=40;
		
		// now we will Display result
		
		System.out.println("\nSEMESTER RESULT");
        System.out.println("Total Marks: " + total + "/ 500");	
        System.out.printf("Percentage: %.2f%%\n", percentage);
        
		if (isPass) {
			System.out.println("Result: PASS");
			
		}
		else {
			System.out.println("Result: FAIL");
		}
		
		// closing Scanner
		sc.close();
		
	}
}

