package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class StudentDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Name:");
		String Name="Bhavya";
		String name=scanner.next();
		System.out.println("Enter Rollnumber");
		int Rollnumber=101;
		int rollnumber=scanner.nextInt();
		System.out.println("Enter Age:");
		int Age=22;
		int age=scanner.nextInt();
		System.out.println("Enter a grade:");
		String Grade="A+";
		String grade=scanner.next();
		scanner.close();

	}

}
