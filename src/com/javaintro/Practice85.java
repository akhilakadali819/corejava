package com.javaintro;
import java.util.Scanner;
public class Practice85 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the age");
	int age = sc.nextInt();
	System.out.println("Do you know java");
	boolean Doyouknowjava = sc.nextBoolean();
	System.out.println("Do you know SQL");
	boolean DoyouknowSQL = sc.nextBoolean();
	if(age>=21 && Doyouknowjava && DoyouknowSQL ) {
		System.out.println("candidate is eligible for a Java Developer job");
	}
	else {
		System.out.println("candidate is not eligible for a Java Developer job");
	}

	}

}
