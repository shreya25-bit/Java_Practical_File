package practicals;

import java.util.Scanner;

public class Weekly_Attendance_Recorder {

	public static void main(String[] args) {

		// Create Scanner object
		Scanner sc = new Scanner(System.in);

		int[] attendance = new int[7];
		int presentDays = 0;

		// Read attendance
		for (int i = 0; i < attendance.length; i++) {

			while (true) {

				System.out.print("Enter Attendance for Day " + (i + 1) + " (1=Present, 0=Absent): ");
				attendance[i] = sc.nextInt();

				if (attendance[i] == 0 || attendance[i] == 1)
					break;

				System.out.println("Invalid Input! Enter only 0 or 1.");
			}

			if (attendance[i] == 1)
				presentDays++;
		}

		int absentDays = 7 - presentDays;
		double percentage = (presentDays / 7.0) * 100;

		// Display report
		System.out.println("\n===== WEEKLY ATTENDANCE =====");

		for (int i = 0; i < attendance.length; i++) {

			if (attendance[i] == 1)
				System.out.println("Day " + (i + 1) + " : Present");
			else
				System.out.println("Day " + (i + 1) + " : Absent");
		}

		System.out.println("Present Days : " + presentDays);
		System.out.println("Absent Days  : " + absentDays);
		System.out.printf("Attendance   : %.2f%%\n", percentage);

		sc.close();
	}
}