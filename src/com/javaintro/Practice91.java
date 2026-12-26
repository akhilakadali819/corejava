package com.javaintro;
import java.util.Scanner;
public class Practice91 {
	public static void main(String[] args) {
		System.out.println("Welcome to Naukri Portal");
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your Full Name");
        String name=sc.nextLine();
        
        System.out.println("Welcome " + name);
        
        System.out.println("enter your Education Qualification");
        String education=sc.nextLine();
        
        System.out.println("enter your Graduation Percentage");
        double percentage=sc.nextDouble();
        
        System.out.println("Enter your Age:");
        int age = sc.nextInt();

        System.out.println("Do you know Java?");
        boolean java = sc.nextBoolean();

        System.out.println("Do you know SQL?");
        boolean sql = sc.nextBoolean();

        System.out.println("Are you a Fresher?");
        boolean fresher = sc.nextBoolean();
      if(percentage>=60) {
    	  System.out.println("Good! Qualification Matched");
    	  if(age >= 18 && age <= 28) {
    		  System.out.println("Age criteria matched");
    		  if(java && sql) {
    			  System.out.println("Technical skills matched");
    			  if(fresher) {
    				  System.out.println("Congratulations " + name);
    				  System.out.println("You are eligible for Fresher Jobs");      
    			  }else {
    					  System.out.println("You can apply for Experienced Jobs");  
                             
    			  }
    		  } else {
    				  System.out.println( "Required skills are missing");
    			  }
    	  } else {
    			  System.out.println("Age criteria not matched");
    		  }
    	  
      } else {
    		  System.out.println("Graduation percentage criteria not matched");
    	  }
    	  
      }
}
	


