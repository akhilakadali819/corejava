package com.javaintro;

public class Practice32 {
    int eID;
    String eName;
    double eSalary;
    Practice32(int eid,String ename,double esalary) {
    	eID=eid;
    	eName=ename;
    	eSalary=esalary;
    }

	public static void main(String[] args) {
		Practice32 b = new Practice32(101,"Akhila",90000.500);
		System.out.println("employeeId:"+b.eID);
		System.out.println("employeeName:"+b.eName);
		System.out.println("employeeName:"+b.eSalary);

	}

}
