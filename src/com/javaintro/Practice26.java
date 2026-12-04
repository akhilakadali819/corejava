package com.javaintro;

import java.util.Scanner;

public class Practice26 {
	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Age:");
		int age = sc.nextInt();

		System.out.println("enter sal");
		double salary = sc.nextDouble();
		System.out.println("Enter your First name : ");
		 sc.nextLine();
		String fname = sc.nextLine();
		System.out.println("Enter your last name : ");
		String lname = sc.nextLine();
		System.out.println("Enter Height:");
		double height = sc.nextDouble();
		System.out.println("Enter Weight:");
		double weight = sc.nextDouble();
		System.out.println("Enter Gender:");
		char gen = sc.next().charAt(0);
		FullName(fname, lname);
		 Age(age);
		 FullName(fname,lname);
		 Salary(salary);
		Height(height);
		Weight(weight);
		Gender(gen);
		sc.close();
	}

	void FullName(String fname, String lname) {
		String FullName = fname + " " + lname;
		System.out.println("My Full name:" + FullName);
	}

	void Age(int age) {
		System.out.println("My Age:" + age);
	}

	void Height(double height) {
		System.out.println("My Height:" + height);
	}

	void Weight(double weight) {
		System.out.println("My Weight:" + weight);
	}

	void Gender(char gen) {
		System.out.println("Gender:" + gen);
	}
		void Salary(double salary) {
			System.out.println("Salary:"+salary);
		}
	}

