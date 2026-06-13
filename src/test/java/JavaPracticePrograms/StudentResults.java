package JavaPracticePrograms;

import java.util.Scanner;

public class StudentResults {

	/*
	 * Input marks of 5 subjects and: 
	 * Calculate total 
	 * Calculate average 
	 * Print Pass/Fail 
	 * Print Grade
	 */

	/*
	 * 90+--> A 80+-->B 70+-->C 50+-->D fail-->U
	 */

	public static void main(String[] args) {
		StudentResults sr = new StudentResults();
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < 10; i++) {
			System.out.println("Enter student marks: ");
			int s1 = sc.nextInt();
			int s2 = sc.nextInt();
			int s3 = sc.nextInt();
			int s4 = sc.nextInt();
			int s5 = sc.nextInt();
			// sr.details(s1, s2, s3, s4, s5);
			int total = sr.totalMarks(s1, s2, s3, s4, s5);
			System.out.println("Total: " + total);
			int averageMarks = averageMarks(total);
			System.out.println("Average Marks: " + averageMarks);
			String resultPorF = result(averageMarks);
			System.out.println("Pass Or Fail: " + resultPorF);
			char grade = getGrade(averageMarks);
			System.out.println("Grade: " + grade);
		}

	}

	public int totalMarks(int s1, int s2, int s3, int s4, int s5) {
		int total = s1 + s2 + s3 + s4 + s5;
		return total;
	}

	public static int averageMarks(int total) {
		int avg = total / 5;
		return avg;
	}

	public static String result(int avg) {
		String PorF;
		if (avg >= 50) {
			PorF = "Pass";
		} else {
			PorF = "Fail";
		}
		return PorF;
	}

	public static char getGrade(int avg) {
		char grade;
		if (avg >= 50) {
			if (avg >= 90) {
				grade = 'A';
			} else if (avg >= 80) {
				grade = 'B';
			} else if (avg >= 70) {
				grade = 'C';
			} else {
				grade = 'D';
			}
		} else {
			grade = 'U';
		}
		return grade;
	}

	public void details(int s1, int s2, int s3, int s4, int s5) {
		int total = s1 + s2 + s3 + s4 + s5;
		int avg = total / 5;
		String PorF;
		char grade;

		if (avg >= 50) {
			PorF = "Pass";
			if (avg >= 90) {
				grade = 'A';
			} else if (avg >= 80) {
				grade = 'B';
			} else if (avg >= 70) {
				grade = 'C';
			} else {
				grade = 'D';
			}
		} else {
			PorF = "Fail";
			grade = 'U';
		}

		System.out.println("Total: " + total);
		System.out.println("Average: " + avg);
		System.out.println("Pass Or Fail: " + PorF);
		System.out.println("Grade: " + grade);
	}

}
