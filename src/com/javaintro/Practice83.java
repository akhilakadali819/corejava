package com.javaintro;
import java.util.Scanner;
public class Practice83 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the marks");
	int marks = sc.nextInt();
	if(marks>=35) {
		System.out.println("Passed");
	}
	else {
		System.out.println("failed");
	}
	}

}
