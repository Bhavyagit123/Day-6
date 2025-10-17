package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class CompoundInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Principle:");
		double P=scanner.nextDouble();
		System.out.println("Enter Rate of interest:");
		double R=scanner.nextDouble();
		System.out.println("Enter Time:");
		double T=scanner.nextDouble();
		double amount=(Math.pow((1+R/100),T));
		double CompoundInterest=amount-P;
		System.out.println("Amount:"+amount);
		System.out.println("Compound Interest:"+CompoundInterest);
		scanner.close();
	}

}
