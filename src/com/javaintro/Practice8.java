package com.javaintro;

public class Practice8 {
	static int count =500;
	int EmployeeID;
	String EmployeeName;
	double EmployeeSalary;
	String EmployeeDepartment;
	void setDetails(String employeename,double salary,String department) {
		count++;
		EmployeeID=count;
		EmployeeName=employeename;
		EmployeeSalary=salary;
		EmployeeDepartment=department;
	}
	void display() {

		System.out.println("EmployeeID:" + EmployeeID);
		System.out.println("EmployeeName:" + EmployeeName);
		System.out.println("EmployeeSalary:" + EmployeeSalary);
		System.out.println("EmployeeDepartment:" + EmployeeDepartment);
		System.out.println("------------------------------------");
		
	}
	public static void main(String[] args) {
		Practice8 a = new Practice8();
		Practice8 b = new Practice8();
		Practice8 c = new Practice8();
		a.setDetails("Akhila",900000,"IT");
		b.setDetails("Kavaya",300000,"sales");
		c.setDetails("Bhanu",400000,"markting");
		a.display();
		b.display();
		c.display();

	}

}
