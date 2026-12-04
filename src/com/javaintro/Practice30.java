package com.javaintro;
import java.util.Scanner;
public class Practice30 {
void main(String[] args) {
	Scanner sc = new Scanner(System.in);
  System.out.println("Enter the EmpName:");
  String empname=sc.nextLine();
  System.out.println("Enter the EmpID:");
  int empid=sc.nextInt();
  System.out.println("Enter the EmpSalary:");
  int empsalary=sc.nextInt();
  System.out.println("Enter the EmpDepartment:");
  sc.nextLine();
  String empdept=sc.nextLine();
  System.out.println("Enter the EmpExperience:");
  double empexp=sc.nextDouble();
  
  EmpName(empname);
  EmpID(empid);
  EmpSalary(empsalary);
  EmpDepartment(empdept);
  EmpExperience(empexp);
  sc.close();

}	
     void EmpName(String empname) {
    	 System.out.println("EmpName:"+empname);
     }
     void EmpID(int empid) {
    	 System.out.println("EmpID:"+empid);
     }
     void EmpSalary(double empsalary) {
    	 System.out.println("Empsalary:"+empsalary);
     }
     void EmpDepartment(String empdept) {
    	 System.out.println("Empdeptartment:"+empdept);
     }
     void EmpExperience(double empexp) {
    	 System.out.println("EmpExperience:"+empexp);
     }

	
}


