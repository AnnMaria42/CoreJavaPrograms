package methodpack;

import java.util.Scanner;

class StudentDetails{
	String name;
	int rollNo;
	double subEng;
	double subMath;
	double subHin;
	double subMal;
	double subSci;
	public StudentDetails(String name, int rollNo, double subEng, double subMath, double subHin, double subMal,
			double subSci) {
		this.name = name;
		this.rollNo = rollNo;
		this.subEng = subEng;
		this.subMath = subMath;
		this.subHin = subHin;
		this.subMal = subMal;
		this.subSci = subSci;
	}
	double sum() {
		return subEng+subMath+subHin+subMal+subSci;
	}
	double avg() {
		double average;
		average = (subEng+subMath+subHin+subMal+subSci)/5;
		return average;
	}
	
}

public class ExamResult {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		System.out.println("Enter the number of students:");
		num = sc.nextInt();
		for(int i=1;i<=num;i++) {
			String name;
			int rollNo;
			double subEng;
			double subMath;
			double subHin;
			double subMal;
			double subSci;
			double sumMarks;
			double averageM;
			boolean pass;
			System.out.println("Enter the student "+i+" details: ");
			System.out.println("Name: ");
			name = sc.next();
			System.out.println("Roll Number: ");
			rollNo = sc.nextInt();
			System.out.println("English: ");
			subEng = sc.nextDouble();
			System.out.println("Maths: ");
			subMath = sc.nextDouble();
			System.out.println("Hindi: ");
			subHin = sc.nextDouble();
			System.out.println("Malayalam: ");
			subMal = sc.nextDouble();
			System.out.println("Science: ");
			subSci = sc.nextDouble();
			StudentDetails sd = new StudentDetails(name,rollNo,subEng,subMath,subHin,subMal,subSci);
			System.out.println();
			System.out.println();
			System.out.println("STUDENT "+i);
			System.out.println("Name: "+name);
			System.out.println("Roll Number: "+rollNo);
			sumMarks = sd.sum();
			System.out.println("Sum : "+sumMarks);
			averageM = sd.avg();
			System.out.println("Average : "+averageM);
			
			if(subEng>=35&&subMath>=35&&subMal>=35&&subHin>=35&&subSci>=35) {
				pass =true;
				System.out.println("Pass");
			}
			else {
				pass = false;
				System.out.println("Fail");
			}
			if(pass) {
				if(averageM>=90) {
					System.out.println("Grade: A+");
				}
				else if(averageM>=80) {
					System.out.println("Grade: A");
				}
				else if(averageM>=70) {
					System.out.println("Grade: B+");
				}
				else if(averageM>=60) {
					System.out.println("Grade: B");
				}
				else if(averageM>=50) {
					System.out.println("Grade: C+");
				}
				else if(averageM>=45) {
					System.out.println("Grade: C");
				}
				else {
					System.out.println("Grade : D+");
				}
			}
			else
				System.out.println("Grade: F");
			System.out.println();
		}
		
		
		sc.close();
	}

}
