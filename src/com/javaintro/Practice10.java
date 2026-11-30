package com.javaintro;

public class Practice10 {
	static int count = 100;
    int EmployeId;
	String EmployeName;
	long MobileNumber; 
	String DepartmentName; 
	double BaseSalary;
	double Totalsalary;
	int Age;
	boolean Active;
	char Gender;
	double Bonus;
	void setDetails(String employeename,long mobilenumber,String departmentname,double basesalary,int age,boolean active,char gender,double bonus) {
		count++;
		EmployeId=count;
		EmployeName=employeename;
		MobileNumber=mobilenumber;
		DepartmentName=departmentname;
		BaseSalary=basesalary;
		Age=age;
		Active=active;
		Gender=gender;
		Bonus=bonus;
	}
	void calculatetotalsalary() {
		Totalsalary=BaseSalary+Bonus;
	}
	void display() {
		calculatetotalsalary();
		System.out.println("EmployeId :"+EmployeId);
		System.out.println("EmployeName :"+EmployeName);
		System.out.println("MobileNumber :"+MobileNumber);
		System.out.println("DepartmentName :"+DepartmentName);
		System.out.println("BaseSalary :"+BaseSalary);
		System.out.println("Age :"+Age);
		System.out.println("Active :"+Active);
		System.out.println("Gender :"+Gender);
		System.out.println("Bonus :"+Bonus);
		System.out.println("Totalsalary :"+Totalsalary);
		System.out.println("----------------------------------");
	}

	public static void main(String[] args) {
		Practice10 a = new Practice10();
		Practice10 b = new Practice10();
		Practice10 c = new Practice10();
		a.setDetails("Akhila",3456789123L,"ECE",25000,22,true,'F',5000);
		b.setDetails("Ramu",1236789567L,"CSE",30000,27,false,'M',1000);
		c.setDetails("Vijaya",6786789567L,"EEE",15000,23,true,'F',2000);
		a.display();
		b.display();
		c.display();

	}

}
