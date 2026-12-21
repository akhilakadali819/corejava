package com.javaintro;
import java.util.Scanner;

public class Practice79 {

	public static void main(String[] args) {
	String s = "Java123";
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the String");
		String s1 = sc.nextLine();
		if(s.equalsIgnoreCase(s1)) {
		System.out.println("Access Granted");	
		}
		else {
			System.out.println(" Not Access Granted");	
		}
	}

}
