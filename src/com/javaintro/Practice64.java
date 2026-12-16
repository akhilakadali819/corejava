package com.javaintro;
import java.util.Scanner;
public class Practice64 {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the first number:");
		int a=sc.nextInt();
		System.out.println("enter the second number:");
		int b=sc.nextInt();
		int c=a;
		a=b;
		b=c;
		System.out.println("a="+a);
		System.out.println("c="+c);
		System.out.println("b="+b);
		System.out.println("sum:"+(a+b));
		
	
	}
	
	
}
