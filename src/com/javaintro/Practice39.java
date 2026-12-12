package com.javaintro;

public class Practice39 {
	String empname;
	double empsalary;
	String companyname;
	Practice39(String empname,double empsalary,String companyname) {
		this.empname=empname;
		this.empsalary=empsalary;
		this.companyname=companyname;
	}
	public static void main(String[] args) {
		Practice39 s = new Practice39("Akhila",50000,"Microsoft");
		System.out.println("EmployeeName:"+s.empname);
		System.out.println("EmployeeSalary:"+s.empsalary);
		System.out.println("CompanyName:"+s.companyname);

	}

}
