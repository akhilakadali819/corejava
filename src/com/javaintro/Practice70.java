package com.javaintro;
import java.util.Scanner;
public class Practice70 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the first number:");
        int a=sc.nextInt();
        System.out.println("enter the second number:");
        int b=sc.nextInt();
        System.out.println("Before swapping");
        System.out.println("a:"+a);
        System.out.println("b:"+b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swapping");
        System.out.println("a:"+a);
        System.out.println("b:"+b);
        
	}

}
