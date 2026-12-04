package com.javaintro;
import java.util.Scanner;
public class Practice28 {
 void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter the first Name:");
	 String fname=sc.nextLine();
	 System.out.println("Enter the Last Name:");
	 String lname=sc.next();
	 System.out.println("Enter the age:");
	 int age=sc.nextInt(); 
	 System.out.println("Enter the RollNumber:");
	 int rollno=sc.nextInt();
	 System.out.println("Enter the Branch:");
	 sc.nextLine();
	 String branch=sc.nextLine();
	 System.out.println("Enter the Grade:");
	 char c=sc.next().charAt(0);
	 StudentName(fname,lname);
	 Age(age);
	 RollNumber(rollno);
	 Branch(branch);
	 Grade(c);
	 sc.close();
	 
	}
 void StudentName(String fname,String lname) {
	 String StudentName=fname + " "+ lname;
	 System.out.println("Full Name:"+StudentName);
	 
 }
 void Age(int age) {
	 System.out.println("Age:"+age);
 }
 void RollNumber(int rollno) {
	 System.out.println("RollNumber:"+rollno);
 }
 void Branch(String branch) {
	 System.out.println("Branch:"+branch);
 }
 void Grade(char c) {
	 System.out.println("Grade:"+c);

}
}
