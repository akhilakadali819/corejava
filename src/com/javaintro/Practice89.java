package com.javaintro;
import java.util.Scanner;
public class Practice89 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the age:");
		int age = sc.nextInt();
		if(age>=18) {
			System.out.println("your eligible for votting");
			if(age>=60) {
				System.out.println("qualified for senior citizen benefits");
			}
		}
			else {
				System.out.println("your are not eligible");
				System.out.println("Not qualified for senior citizen benefits");
				
				
			}
		}

	}


