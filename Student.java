package com.codegnan.javafundamentals;
import java.util.Scanner;
public class Student {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name;
		int roll_no;
		int age;
		char Grade;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Student Name");
		name = sc.next();
		System.out.println("Enter Student Roll no");
		roll_no=sc.nextInt();
		System.out.println("Enter Student Age");
		age = sc.nextInt();
		System.out.println("Enter Student Grade");
		Grade = sc.next().charAt(0);
		System.out.println("Student name : " +name);
		System.out.println("Student name : " +roll_no);
		System.out.println("Student name : " +age);
		System.out.println("Student name : " +Grade);
}
}