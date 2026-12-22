package com.javaintro;
import java.util.Scanner;
public class Practice84 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the marks");
		int marks = sc.nextInt();
		System.out.println("enter the attendance");
		int attendance = sc.nextInt();
		if(marks>=90 && attendance >= 75) {
			System.out.println("eligible for a scholarship");
		}
		else {
			System.out.println("Not eligible for a scholarship");
		}
	}

}
