package com.javaintro;

public class Practice37 {
	int eid;
	String ename;
	double basicSalary;
	double bonus;
	double totalsalary;
	
	Practice37() {
		eid = 0;
        ename = "Unknown";
        basicSalary = 0.0;
		
	}
    Practice37(int eid,String ename,double basicsalary) {
    	this.eid=eid;
    	this.ename=ename;
    	this.basicSalary=basicsalary;
		
	}
    double bonuscalculate() {
    	double bonus=basicSalary*10/100;
    	return bonus;
    }
    double TotalSalary() {
    	  double bonus=bonuscalculate();
    	double totalsalary=basicSalary+bonus; 
    	return totalsalary;
    }
	public static void main(String[] args) {
		Practice37 a=new Practice37(101,"Akhila",30000);
		System.out.println("EmployeeTotalsalary:"+a.TotalSalary());

	}

}
