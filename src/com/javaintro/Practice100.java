package com.javaintro;
import java.util.Scanner;
public class Practice100 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn="";
		do {
        System.out.println("enter the first number");
        int a=sc.nextInt();
        System.out.println("enter the another number");
        int b=sc.nextInt();
        System.out.println("enter a symbols like +,-,*,/,%");
        String symb=sc.next();
         switch(symb) {
         case "+" -> System.out.println("sum of the two numbers : "+(a+b));
         case "-" -> System.out.println("difference of the two numbers : "+(a-b));
         case "*" -> System.out.println("product of the two numbers : "+(a*b));
         case "/" -> System.out.println("divided of the two numbers : "+(a/b));
         case "%" -> System.out.println("reminder of the two numbers : "+(a%b));
         default -> System.out.println("Invalid symbol proceed");
         }
         System.out.println("Do you want to continue ..? Click Y for yes N for No ");
         yn=sc.next();
		}
         while(yn.equalsIgnoreCase("y"));
        	System.out.println("Exist from the Calculation!!");	 
        	       
	}

}
