package com.javaintro;

public class Practice40 {
	String empname;
	double empsalary;
	String companyname;
	Practice40(String empname,double empsalary,String companyname) {
		this.empname=empname;
		this.empsalary=empsalary;
		this.companyname=companyname;
	}
	void display() {
		System.out.println("main method started");
		System.out.println("EmployeeName:"+empname);
		System.out.println("EmployeeSalary:"+empsalary);
		System.out.println("CompanyName:"+companyname);
		System.out.println("main method ended");

	}
	public static void main(String[] args) {
		Practice40 s = new Practice40("Akhila",50000,"Microsoft");
		s.display();
		
	}

}
