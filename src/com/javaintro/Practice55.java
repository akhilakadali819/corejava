package com.javaintro;

class Employee {
	int empid;
	String empName;
	Employee() {
		System.out.println("No-arg constructor");
	}
    Employee(int empid,String empName) {
    	 this.empid = empid;
    	 this.empName = empName;
    	System.out.println("parameterized constructor");
    }
}
class Developer extends Employee {
	String programminglanguage;
	Developer(int empid,String empName,String programminglanguage) {
		super(empid,empName);
		this.programminglanguage="java full stack";
	}
}

public class Practice55 {
	public static void main(String[] args) {
		Developer s = new Developer(101,"Akhila","java full stack");
		
		System.out.println("employeeID:"+s.empid);
		System.out.println("employeeName:"+s.empName);
		System.out.println("programminglanguage:"+s.programminglanguage);
		

	}

}
