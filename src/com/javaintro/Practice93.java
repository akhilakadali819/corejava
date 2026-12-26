package com.javaintro;
import java.util.Scanner;
public class Practice93 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
    	int year = sc.nextInt();
    	if(year%4==0) {
    	if(year%100==0) {
    		if(year%400==0)
    		System.out.println("leap year");
    	
    	else {
			System.out.println("is not leap year");
		}
    	}
    	else {
			System.out.println("is  leap year");
		}
	}else {
			System.out.println("is not leap year");
		}
    	
	

}

}