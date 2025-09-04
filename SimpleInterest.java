package com.codegnan.javafundamentals;
import java.util.Scanner;
public class SimpleInterest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Principle");
		int p = sc.nextInt();
		System.out.println("Enter Rate of Interest");
		int r = sc .nextInt();
		System.out.println("Enter Time Period");
		int t = sc.nextInt();
		int Simple_Interest = (p*t*r)/100;
		int Total_Amount = Simple_Interest + p ;
		System.out.println("Simple Interest : "+Simple_Interest);
		System.out.println("Amount : "+Total_Amount);
		sc.close();

	}

}
