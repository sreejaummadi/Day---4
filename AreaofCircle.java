package com.codegnan.javafundamentals;
import java.util.Scanner;
public class AreaofCircle {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter Radius of the Circle");
		int radius = sc.nextInt();
		double area = 3.14*radius*radius;
		System.out.println("Area of the Circle "+area);
		sc.close();
	}
}