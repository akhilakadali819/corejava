package com.javaintro;
import java.util.Scanner;
public class Practice97 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int a = sc.nextInt();
		System.out.println("enter another number");
		int b = sc.nextInt();
		System.out.println("Enter a symbol like + - * / % ");
		String symb=sc.next();
		switch(symb) {
		case "+" -> System.out.println("sum of two numbers "+(a+b));
		case "-" -> System.out.println("difference of two numbers "+(a-b));
		case "*" -> System.out.println("sum of two numbers "+(a*b));
		case "/" -> System.out.println("sum of two numbers "+(a/b));
		case "%" -> System.out.println("sum of two numbers "+(a%b));
		default -> System.out.println("Invalid Symbol");
		}
	}

}
