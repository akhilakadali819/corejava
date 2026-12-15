package com.javaintro;

public class Practice62 {

	static int id = 101;
	int empid;
	String empName;
	double Salary;
	Practice62(String empName,double Salary) {
	this.empid=id++;
	this.empName=empName;
	this.Salary=Salary;	
	}
	Practice62(Practice62 s1) {
		this.empid=Practice62.id++;
		this.empName=s1.empName;
		this.empName=s1.empName;
		this.Salary=s1.Salary;	
	}
	void display() {
		System.out.println("EmployeeID:"+empid);
		System.out.println("EmployeeName:"+empName);
		System.out.println("EmployeeSalary:"+Salary);
		
	}
	public static void main(String[] args) {
		Practice62 s = new Practice62("Akhila",50000);
		Practice62 s2 = new Practice62(s);
		s.display();
		s2.display();
		
	}

}
