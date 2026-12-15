package com.javaintro;

public class Practice63 {

	static int id = 101;
	int empid;
	String empName;
	double Salary;
	Practice63(String empName,double Salary) {
	this.empid=id++;
	this.empName=empName;
	this.Salary=Salary;	
	}
	Practice63(Practice63 s1) {
		this.empid=Practice63.id++;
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
		Practice63 s = new Practice63("Akhila",50000);
		Practice63 s2 = new Practice63(s);
		s.display();
		s2.display();
		
	}

}
