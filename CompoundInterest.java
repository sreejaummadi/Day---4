package com.codegnan.javafundamentals;
import java.util.Scanner;
public class CompoundInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Principle");
		double principle = sc.nextInt();
		System.out.println("Enter Rate of Interest");
		double rate = sc.nextInt();
		System.out.println("Enter Time Period");
		double time = sc.nextInt();
		double Amount = principle*Math.pow(1+rate/100,time);
		double Compound_Interest = Amount - principle;
		System.out.println("Compount Intetest : "+Compound_Interest);
		System.out.println("Amount : "+Amount);
		sc.close();
		}
}