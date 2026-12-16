package com.javaintro;
import java.util.Scanner;
public class Practice69 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the first number:");
    int a = sc.nextInt();
    System.out.println("enter the second number:");
    int b=sc.nextInt();
    int temp;
   temp=a;
    a=b;
    b=temp;
    	System.out.println("a:"+a);
    	System.out.println("b:"+b);
    	System.out.println("temp:"+temp);
    	
    
	}

}
