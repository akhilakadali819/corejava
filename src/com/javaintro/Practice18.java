package com.javaintro;

public class Practice18 {
	Integer employeeId;
	String employeeName;
	Double BasicSalary;
	Double Hra;
	Double Bonus;
	Double Deductions;
	double TotalSalary;
	void setDetails(Integer employeeid,String employeename,Double basicsalary,Double hra,Double bonus,Double deductions) {
		employeeId=employeeid;
		employeeName=employeename;
		BasicSalary=basicsalary;
		Hra=hra;
		Bonus=bonus;
		Deductions=deductions;
	}
	void calculateSalary() {
		double basicsalary=BasicSalary;
		double hra=Hra;
		double bonus=Bonus;
		double deductions=Deductions;
		TotalSalary=basicsalary + hra+bonus-deductions;
	}
	void displayDetails() {
		System.out.println("employeeId:"+employeeId);
		System.out.println("employeeName:"+employeeName);
		System.out.println("BasicSalary:"+BasicSalary);
		System.out.println("Hra:"+Hra);
		System.out.println("Bonus:"+Bonus);
		System.out.println("Deductions:"+Deductions);
		System.out.println("TotalSalary:"+TotalSalary);
	}
	public static void main(String[] args) {
	Practice18 t=new Practice18();	
	t.setDetails(121,"Akhila",90000.00,5000.00,2000.00,1000.00);
    t.calculateSalary();
    t.displayDetails();
	}
}
