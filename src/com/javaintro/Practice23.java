package com.javaintro;

public class Practice23 {
	static String companyName = "TCS";
			int employeeId;
			String employeeName;
	public static void main(String[] args) {
		Practice23 emp1 = new Practice23();
		Practice23 emp2 = new Practice23();
		emp1.employeeId=101;
		emp1.employeeName="Rahul";
		emp2.employeeId=102;
		emp2.employeeName="priya";
		System.out.println("companyName:"+Practice23.companyName);
		System.out.println("employee1 Id:"+emp1.employeeId);
		System.out.println("employee1 Name:"+emp1.employeeName);
		System.out.println("employee2 Id:"+emp2.employeeId);
		System.out.println("employee2 Name:"+emp2.employeeName);
	}

}
