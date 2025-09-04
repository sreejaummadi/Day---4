package com.codegnan.javafundamentals;
import java.util.Scanner;
public class Simple_Compound {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Principle:");
		double principle = sc.nextDouble();
		System.out.println("Enter Rate of interest");
		double rate = sc.nextDouble();
		System.out.println("Enter Time in Months");
		double time=sc.nextDouble();
		double simple_Interest = (principle*rate*time*1/12)/100;
		double Amount = principle*Math.pow(1+rate/100, time*1/12);
		double Compound_Interest = Amount - principle;
		System.out.println("Simple Intrest : "+simple_Interest);
		System.out.println("Compount Interest : "+Compound_Interest);
		sc.close();		
	}
}
