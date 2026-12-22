package com.javaintro;
import java.util.Scanner;
public class Practice87 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the age");
		int age = sc.nextInt();
		boolean driving=true;
		boolean passedthedrivingtest=true;
		if(age>=18 && driving && passedthedrivingtest) {
		System.out.println("Driving License is Eligibile");	
		}
		else {
			System.out.println("Driving License is not Eligibile");		
		}

	}

}
