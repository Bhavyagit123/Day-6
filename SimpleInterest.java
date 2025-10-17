package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a Principal:");
		double P=scanner.nextDouble();
		System.out.println("Enter rate of interest");
		double R=scanner.nextDouble();
		System.out.println("Enter time:");
		double T=scanner.nextDouble();
		double SimpleInterest=(P*R*T)/100;
		System.out.println("Total amount:"+SimpleInterest);
		scanner.close();

	}

}
