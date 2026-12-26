package com.javaintro;
import java.util.Scanner;
public class Practice98 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("1.Circle");
		System.out.println("2.Rectangle");
		System.out.println("3.Square");
		System.out.println("4.Traingle");
		System.out.println("enter the choice");
	   int choice = sc.nextInt();   
       switch(choice) {
       case 1 -> {
       System.out.println("Enter radius : ");
       double r=sc.nextDouble();
       System.out.println("Area of circle: " + (3.14*r*r));
       }
       case 2 -> {
    	   System.out.println("Enter length : ");
    	   double l = sc.nextDouble();
    	   System.out.println("Enter breadth : ");
    	   double b = sc.nextDouble();
    	   System.out.println("Area of rectangle : " +(l*b));
       }
    	   case 3 -> {
    		System.out.println("enter the side : ");
    		double s = sc.nextDouble();
    		System.out.println("Area of square : " +(s*s));
    	   }
    	   case 4 -> {
    		   System.out.println("enter the base  : ");
    		   double b = sc.nextDouble();
    		   System.out.println("enter the height : ");
    		   double h = sc.nextDouble();
    		   System.out.println("Area of Triangle : " +(0.5*b*h));
    	   }
    		default ->  System.out.println("Invalid choice");   
    	   }
       }
       
       }